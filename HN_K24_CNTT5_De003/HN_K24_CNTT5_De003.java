package HN_K24_CNTT5_De003;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HN_K24_CNTT5_De003 {
    static Scanner sc = new Scanner(System.in);

//    1. Đếm từng loại kí tự: Nhập vào một chuỗi ký tự hỗn hợp (bao gồm chữ cái, số và ký tự đặc biệt) từ bàn phím.
//    Yêu cầu:
//            - Đếm số lượng ký tự của từng nhóm.
//            - In ra màn hình số lượng của nhóm có nhiều ký tự nhất.
    static void cau1P1(){
        System.out.println("Nhap vao chuoi ky tu hon hop(chu cai,so,dac biet):");
        String s = sc.nextLine();
        int letter = 0;
        int digit = 0;
        int other = 0;
        for(char c : s.toCharArray()){
            if(Character.isLetter(c)){
                letter++;
            }else if(Character.isDigit(c)){
                digit++;
            }else {
                other++;
            }
        }
        int max = Math.max(letter,Math.max(digit,other));
        System.out.println(max);
    }

//    2. Nhập vào một chuỗi ký tự là họ tên đầy đủ từ bàn phím.
//    Ví dụ: "Nguyen Tran Tuan Minh"
//    Giả sử tại Rikkei Education muốn tạo hàng loạt cho mỗi sinh viên 1 tài khoản email, chuỗi nhập vào là Họ tên đầy đủ. Hãy:
//       - Xóa khoảng trắng thừa trong chuỗi nhập.
//- Chuyển đổi chuỗi họ tên sang định dạng email.
//- Quy tắc: Viết thường toàn bộ, ghép theo cấu trúc: tên + chữ cái đầu của họ và tên đệm + @rikkei.edu.com.
    static void cau1P2(){
        System.out.println("Nhap vao mot chuoi ki tu la ho ten day du:");
        String s = sc.nextLine().trim().replaceAll("\\s+"," ");
        String[] firstNum = s.split(" ");
        String lastNum = firstNum[firstNum.length-1].toLowerCase();
        StringBuilder sb = new StringBuilder(lastNum);
        for(int i= 0; i < firstNum.length -1 ; i++){
            sb.append(Character.toLowerCase(firstNum[i].charAt(0)));
        }
        sb.append("@rikkei.edu.com");
        System.out.println(sb.toString());
    }

    // Cau 2
//  1. Tìm cặp số liền kề có tổng lớn nhất: Duyệt mảng để tìm ra hai phần tử đứng ngay cạnh nhau có tổng giá trị lớn nhất.
    static void cau2P1(){
        System.out.println("Nhap vao so luong mang:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Nhap vao mang so nguyen:");
        for(int i = 0; i < n; i++){

            arr[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        int a = 0, b = 0;
        for(int i = 0; i < n-1; i++){
            int sum = arr[i] + arr[i+1];
            if(sum > max){
                max = sum;
                a = arr[i];
                b = arr[i+1];
            }
        }
        System.out.println("Cap so lien ke co tong lon nhat: " + a + " va " + b + " La: " + max);
    }

//    2. Sắp xếp mảng theo điều kiện (Chẵn/Lẻ): Nhập vào mảng số nguyên arr gồm n phần tử.
//    Hãy sắp xếp các phần tử trong mảng sao cho các số lẻ đứng trước và giảm dần, các số chẵn đứng sau và tăng dần.
    static void cau2P2(){
        System.out.println("Nhap vao so luong mang:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            System.out.println("Nhap vao mang so nguyen:");
            arr[i] = sc.nextInt();
        }
        List<Integer> odd = new ArrayList<>();
        List<Integer> even = new ArrayList<>();
        for(int x : arr){
            if(x % 2 != 0){
                odd.add(x);
            }else {
                even.add(x);
            }
        }
    }

    //Cau 3
//    Nhập vào mảng số nguyên arr gồm n phần tử. Hãy thực hiện các yêu cầu sau:
//    - Lọc dữ liệu: Tìm và chỉ giữ lại các phần tử có giá trị lớn hơn 100.
//    - Sắp xếp: Sắp xếp các phần tử hợp lệ vừa lọc được theo thứ tự tăng dần của tổng các chữ số cấu tạo nên số đó.

//    static int digitSum(int x){
//        int sum = 0;
//        while (x > 0) {
//            sum += x % 10;
//            x /= 10;
//        }
//        return sum;
//    }

    static void cau3(){
        System.out.println("Nhap vao so luong mang:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            System.out.println("Nhap vao mang so nguyen:");
            arr[i] = sc.nextInt();
        }
        List<Integer> list = new ArrayList<>();
        for(int x : arr){
            if(x > 100){
                list.add(x);
            }
        }
        if(list.isEmpty()){
            System.out.println("Khong co phan tu hop le");
            return;
        }

    }

    public static void main(String[] args) {
        cau1P1();
        cau1P2();
        cau2P1();
//        cau2P2();
//        cau3();
    }
}
