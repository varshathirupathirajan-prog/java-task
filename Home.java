import java.util.Scanner;

public class Home {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int prev2 = 0;
        int prev1 = 0;
        for (int i = 0; i < arr.length; i++) {
            int current;
            if (prev2 + arr[i] > prev1) {
                current = prev2 + arr[i];
            } else {
                current = prev1;
            }
            prev2 = prev1;
            prev1 = current;
        }
        System.out.println("Maximum money: " + prev1);
        sc.close();
    }
}