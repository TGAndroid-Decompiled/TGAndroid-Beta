package defpackage;
public abstract class ehf {
    public static int a(gyd gydVar) {
        int i;
        int i2 = 0;
        for (Object obj : gydVar) {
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
