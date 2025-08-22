import java.util.Scanner;

public class ucakBileti {
    public static void main(String[] args) {

        int age, type;
        double km, perKm = 0.10, total, ageDis, ageDis2, ageDis3, typeDis, typeDis2, typeDis3, typeDis4;

        Scanner inp = new Scanner(System.in);

        System.out.print("Mesafeyi km cinsinde giriniz : ");
        km = inp.nextDouble();

        System.out.print("Yaşınızı giriniz : ");
        age = inp.nextInt();

        System.out.print("Yolculuk tipini seçiniz => 1-Tek yön 2-Gidiş-Dönüş : ");
        type = inp.nextInt();

        if((km < 0 || age < 0) || !(type == 1 || type == 2)){
            System.out.println("Hatalı veri girdiniz!");
        }

        total = km * perKm;

        ageDis = (total - (total * 0.50));
        ageDis2 = (total - (total * 0.10));
        ageDis3 = (total - (total * 0.30));

        typeDis = (ageDis - (ageDis * 0.20));
        typeDis2 = (ageDis2 - (ageDis2 * 0.20));
        typeDis3 = (ageDis3 - (ageDis3 * 0.20));
        typeDis4 = (total - (total * 0.20));


        // Tek yön :

        if(type == 1 && age < 12){
            System.out.println("Toplam tutar : " + ageDis);
        }else if(type == 1 && (age < 24 && age > 12)){
            System.out.println("Toplam tutar : " + ageDis2);
        } else if(type == 1 && age > 65){
            System.out.println("Toplam tutar : " + ageDis3);
        } else if(type == 1){
            System.out.println("Toplam tutar : " + total);
        }

        // Gidiş-Dönüş :

       if(type == 2 && age < 12){
            System.out.println("Toplam tutar : " + typeDis * 2);
        } else if(type == 2 && (age < 24 && age > 12)){
            System.out.println("Toplam tutar : " + typeDis2 * 2);
        } else if(type == 2 && age > 65){
            System.out.println("Toplam tutar : " + typeDis3 * 2);
        } else if (type == 2){
            System.out.println("Toplam tutar : " + typeDis4 * 2);
        }

    }
}
