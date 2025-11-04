import java.util.Scanner;

public class LUA3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Meminta jumlah siswa
        System.out.print("Masukkan jumlah siswa: ");
        int jumlahSiswa = input.nextInt();

        double totalNilai = 0; // untuk menyimpan jumlah total nilai

        // Perulangan untuk memasukkan nilai setiap siswa
        for (int i = 1; i <= jumlahSiswa; i++) {
            System.out.print("Masukkan nilai siswa ke-" + i + ": ");
            double nilai = input.nextDouble();
            totalNilai += nilai; // menambahkan nilai ke total
        }

        // Menghitung rata-rata
        double rataRata = totalNilai / jumlahSiswa;

        // Menampilkan hasil
        System.out.println("\n=== HASIL REKAPITULASI NILAI ===");
        System.out.println("Jumlah siswa : " + jumlahSiswa);
        System.out.println("Total nilai  : " + totalNilai);
        System.out.println("Nilai rata-rata: " + rataRata);

        input.close();
    }
}
