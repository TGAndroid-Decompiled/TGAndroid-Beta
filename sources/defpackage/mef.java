package defpackage;
public abstract class mef {
    public static int a(qvd qvdVar) {
        int i;
        int i2 = 0;
        for (Object obj : qvdVar) {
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
