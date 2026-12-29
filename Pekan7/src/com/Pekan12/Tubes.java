package Pekan12;

import java.util.ArrayList;
import java.util.Scanner;

public class Tubes {
    public static final Scanner input = new Scanner(System.in);

    public static final ArrayList<String> nama = new ArrayList<>();
    public static final ArrayList<String> tanggal = new ArrayList<>();
    public static final ArrayList<String> jenis = new ArrayList<>();
    public static final ArrayList<Integer> nominal = new ArrayList<>();

    public static double hitungTotal(ArrayList<Integer> pengeluaran, int indeks) {
        if (indeks == 0) {
            return pengeluaran.get(0);
        }
        return pengeluaran.get(indeks) + hitungTotal(pengeluaran, indeks - 1);
    }

    public static int hitungSisaSaldo(int saldo, ArrayList<Integer> pengeluaran, int indeks) {
        if (indeks == pengeluaran.size()) {
            return saldo;
        }
        return hitungSisaSaldo(saldo - pengeluaran.get(indeks), pengeluaran, indeks + 1);
    }

    public static boolean validasiInput(String namaTransaksi, String tanggalTransaksi,
            String jenisTransaksi, int jumlah) {
        if (namaTransaksi.isEmpty() || tanggalTransaksi.isEmpty()
                || jumlah <= 0 || jumlah > 5_000_000) {
            return false;
        }

        return jenisTransaksi.equalsIgnoreCase("Pemasukan")
                || jenisTransaksi.equalsIgnoreCase("Pengeluaran");
    }

    public static void tambahTransaksi() {
        System.out.print("Nama transaksi: ");
        String namaTransaksi = input.nextLine();

        System.out.print("Tanggal: ");
        String tanggalTransaksi = input.nextLine();

        System.out.print("Jenis (Pemasukan/Pengeluaran): ");
        String jenisTransaksi = input.nextLine();

        System.out.print("Nominal: ");
        int jumlah = input.nextInt();
        input.nextLine();

        if (!validasiInput(namaTransaksi, tanggalTransaksi, jenisTransaksi, jumlah)) {
            System.out.println("Input tidak valid!");
            return;
        }

        nama.add(namaTransaksi);
        tanggal.add(tanggalTransaksi);
        jenis.add(jenisTransaksi);
        nominal.add(jumlah);
        System.out.println("Transaksi berhasil disimpan!");
    }

    public static double hitungRataRata(String bulan) {
        long totalPengeluaran = 0;
        int jumlahTransaksi = 0;

        for (int i = 0; i < nominal.size(); i++) {
            String tanggalTransaksi = tanggal.get(i);
            if (jenis.get(i).equalsIgnoreCase("Pengeluaran")
                    && tanggalTransaksi.length() > 3
                    && tanggalTransaksi.substring(3).equals(bulan)) {
                totalPengeluaran += nominal.get(i);
                jumlahTransaksi++;
            }
        }

        if (jumlahTransaksi == 0) {
            return 0;
        }

        return (double) totalPengeluaran / jumlahTransaksi;
    }

    public static void urutkanPengeluaran(ArrayList<Integer> data) {
        bubbleSort(data);
        System.out.println("Hasil pengurutan: " + data);
    }

    public static void cariPengeluaran(ArrayList<Integer> data, int cari) {
        bubbleSort(data);

        int hasil = binarySearch(data, cari);
        if (hasil == -1) {
            System.out.println("Pengeluaran tidak ditemukan!");
            return;
        }

        System.out.println("Pengeluaran ditemukan!");
        System.out.println("Nominal: Rp" + data.get(hasil));
        System.out.println("Ditemukan pada indeks ke-" + hasil);
        System.out.println("Posisi data ke-" + (hasil + 1));
    }

    public static void tampilkanRekap() {
        long pemasukan = 0;
        long pengeluaran = 0;

        for (int i = 0; i < nama.size(); i++) {
            int jumlah = nominal.get(i);
            System.out.println(nama.get(i) + " - " + tanggal.get(i) + " - "
                    + jenis.get(i) + " - Rp" + jumlah);

            if (jenis.get(i).equalsIgnoreCase("Pemasukan")) {
                pemasukan += jumlah;
            } else {
                pengeluaran += jumlah;
            }
        }

        System.out.println("Total pemasukan: Rp" + pemasukan);
        System.out.println("Total pengeluaran: Rp" + pengeluaran);
        System.out.println("Sisa saldo: Rp" + (pemasukan - pengeluaran));
    }

    public static void bubbleSort1(ArrayList<Integer> data) {
        for (int i = 0; i < data.size() - 1; i++) {
            for (int j = 0; j < data.size() - 1 - i; j++) {
                if (data.get(j) > data.get(j + 1)) {
                    int sementara = data.get(j);
                    data.set(j, data.get(j + 1));
                    data.set(j + 1, sementara);
                }
            }
        }
    }
        public static void bubbleSort2(ArrayList<Integer> data) {
            for (int i = 0; i < data.size() - 1; i++) {
                for (int j = 0; j < data.size() - 1 - i; j++) {
                    if (data.get(j) < data.get(j + 1)) {
                        int temp = data.get(j);
                        data.set(j, data.get(j + 1));
                        data.set(j + 1, sementara);
                    }
                }
            }
    }

    public static int binarySearch(ArrayList<Integer> data, int cari) {
        int awal = 0;
        int akhir = data.size() - 1;

        while (awal <= akhir) {
            int tengah = awal + (akhir - awal) / 2;

            if (data.get(tengah) == cari) {
                return tengah;
            } else if (data.get(tengah) < cari) {
                awal = tengah + 1;
            } else {
                akhir = tengah - 1;
            }
        }

        return -1;
    }

    public static ArrayList<Integer> ambilPengeluaran() {
        ArrayList<Integer> data = new ArrayList<>();

        for (int i = 0; i < nominal.size(); i++) {
            if (jenis.get(i).equalsIgnoreCase("Pengeluaran")) {
                data.add(nominal.get(i));
            }
        }

        return data;
    }

    public static void main(String[] args) {
        int pilihan = 0;

        while (pilihan != 6) {
            System.out.println("\n=== MANAJEMEN KEUANGAN ===");
            System.out.println("1. Tambah Transaksi");
            System.out.println("2. Hitung Rata-rata");
            System.out.println("3. Urutkan Pengeluaran");
            System.out.println("4. Cari Pengeluaran");
            System.out.println("5. Tampilkan Rekap");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tambahTransaksi();
                    break;
                case 2:
                    System.out.print("Bulan (MM-yyyy): ");
                    String bulan = input.nextLine();
                    System.out.println("Rata-rata: Rp" + hitungRataRata(bulan));
                    break;
                case 3:
                    urutkanPengeluaran(ambilPengeluaran());
                    break;
                case 4:
                    System.out.print("Nominal yang dicari: ");
                    int cari = input.nextInt();
                    input.nextLine();
                    cariPengeluaran(ambilPengeluaran(), cari);
                    break;
                case 5:
                    tampilkanRekap();
                    break;
                case 6:
                    System.out.println("Program selesai!");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
            }
        }

        input.close();
    }
}
