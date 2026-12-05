import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class session04_btvn1 {
    public static void main(String[] args) {
        // Tao may nhap
        Scanner sc = new Scanner(System.in);

        // Khoi tao mang
        System.out.print("Nhap kich thuoc mang: ");
        int size = Integer.parseInt(sc.nextLine());
        int[] array = new int[size];

        System.out.println("Nhap gia tri cua mang: ");
        for (int i = 0; i < size; i++) {
            System.out.printf("Gia tri thu %d%n", i + 1);
            array[i] = Integer.parseInt(sc.nextLine());
        }

        // Sap xep mang bang thuat toan Selection Sort
        selectionSort(array);

        // Dau ra
        System.out.println("Mang da sap xep theo thu tu giam dan: ");
        System.out.println(Arrays.toString(array));
        System.out.printf("Phan tu lon nhat trong mang la: %d", array[0]);

        // Dong may nhap
        sc.close();
    }

    // Sap xep chon selectionSort
    public static void selectionSort(int[] array){
        for (int i = 0; i < array.length - 1; i++){
           int maxIndex = i;
           for(int j = i+1; j < array.length; j++){
                if (array[j] > array[maxIndex]){
                    maxIndex = j;
                }
           }
           // Doi cho phan tu lon nhat voi phan tu dau tien
           int temp = array[maxIndex];
           array[maxIndex] = array[i];
           array[i] = temp;
        }

    }
}