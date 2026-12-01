package defpackage;
public abstract class mbf {
    public static int a(tsd tsdVar) {
        int i;
        int i2 = 0;
        for (Object obj : tsdVar) {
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
