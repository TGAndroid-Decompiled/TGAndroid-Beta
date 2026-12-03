package defpackage;
public abstract class pcf {
    public static int a(vtd vtdVar) {
        int i;
        int i2 = 0;
        for (Object obj : vtdVar) {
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
