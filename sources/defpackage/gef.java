package defpackage;
public abstract class gef {
    public static int a(lvd lvdVar) {
        int i;
        int i2 = 0;
        for (Object obj : lvdVar) {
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
