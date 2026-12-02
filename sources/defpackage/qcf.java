package defpackage;
public abstract class qcf {
    public static int a(wtd wtdVar) {
        int i;
        int i2 = 0;
        for (Object obj : wtdVar) {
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
