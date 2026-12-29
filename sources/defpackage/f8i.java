package defpackage;
public abstract class f8i {
    public static int a(mog mogVar) {
        int i;
        int i2 = 0;
        for (Object obj : mogVar) {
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
