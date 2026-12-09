package defpackage;
public abstract class hff {
    public static int a(jwd jwdVar) {
        int i;
        int i2 = 0;
        for (Object obj : jwdVar) {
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
