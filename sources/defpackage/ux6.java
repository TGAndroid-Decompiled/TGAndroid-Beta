package defpackage;
public abstract class ux6 {
    public static volatile qv3 a;
    public static volatile qv3 b;
    public static final sye c = new Object();

    public static qv3 a() {
        if (b == null) {
            synchronized (ux6.class) {
                if (b == null) {
                    b = new qv3("mapIO", true);
                }
            }
        }
        return b;
    }

    public static qv3 b() {
        if (a == null) {
            synchronized (ux6.class) {
                if (a == null) {
                    a = new qv3("mapNetwork", true);
                }
            }
        }
        return a;
    }
}
