package defpackage;
public abstract class s8f {
    public static int a(aqd aqdVar) {
        int i;
        int i2 = 0;
        for (Object obj : aqdVar) {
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
