package defpackage;
public abstract class maf {
    public static int a(srd srdVar) {
        int i;
        int i2 = 0;
        for (Object obj : srdVar) {
            if (obj != null) {
                i = obj.hashCode();
            } else {
                i = 0;
            }
            i2 += i;
        }
        return i2;
    }
}
