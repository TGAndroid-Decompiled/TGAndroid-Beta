package defpackage;
public abstract class juf {
    public static int a(dbe dbeVar) {
        int i;
        int i2 = 0;
        for (Object obj : dbeVar) {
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
