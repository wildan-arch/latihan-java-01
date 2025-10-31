package arraymatrix;

import java.util.Scanner;

public class ArrayMatrix {
    
    public static void main(String[] args) {
        
        Scanner a = new Scanner(System.in);
        int[][] matrix_a = new int[3][3];
        int[][] matrix_b = new int[3][3];
        int baris = matrix_a.length;   
        int kolom = matrix_a[0].length;
        
        // Mengisi matrix_a
        System.out.println("Masukkan matrix_a:");
        for(int i = 0; i < baris; i++) {
            for(int j = 0; j < kolom; j++) {
                System.out.print("matrix_a [" + i + "][" + j + "]: ");
                matrix_a[i][j] = a.nextInt();
            }
        }
        System.out.println();

        // Mengisi matrix_b  
        System.out.println("Masukkan matrix_b:");
        for(int i = 0; i < baris; i++) {
            for(int j = 0; j < kolom; j++) {
                System.out.print("matrix_b [" + i + "][" + j + "]: ");
                matrix_b[i][j] = a.nextInt();
            }
        }
        
        // Penjumlahan matrix
        int[][] hasil = new int[baris][kolom];  // Gunakan baris dan kolom
        for(int i = 0; i < baris; i++) {
            for(int j = 0; j < kolom; j++) {
                hasil[i][j] = matrix_a[i][j] + matrix_b[i][j];
            }
        }
        
        // Tampilkan hasil
        System.out.println("\nHasil Penjumlahan Matrix:");
        for(int i = 0; i < baris; i++) {
            System.out.print("[");                  
            for(int j = 0; j < kolom; j++) {       
                System.out.print(hasil[i][j]);    
                if(j < (kolom - 1)){                
                    System.out.print(",");
                }else {
                System.out.print("]");
            }
           
        }
         System.out.println();
         
         
        a.close(); // Tutup Scanner
    }
}
}