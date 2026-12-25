package defpackage;
public abstract class btf {
    public static int a(v9e v9eVar) {
        int i;
        int i2 = 0;
        for (Object obj : v9eVar) {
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
