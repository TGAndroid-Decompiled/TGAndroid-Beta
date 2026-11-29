package defpackage;
public abstract class e9f {
    public static int a(mqd mqdVar) {
        int i;
        int i2 = 0;
        for (Object obj : mqdVar) {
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
