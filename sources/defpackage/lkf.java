package defpackage;
public abstract class lkf {
    public static int a(s1e s1eVar) {
        int i;
        int i2 = 0;
        for (Object obj : s1eVar) {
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
