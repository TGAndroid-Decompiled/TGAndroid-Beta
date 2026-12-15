package defpackage;
public abstract class sgf {
    public static int a(uxd uxdVar) {
        int i;
        int i2 = 0;
        for (Object obj : uxdVar) {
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
