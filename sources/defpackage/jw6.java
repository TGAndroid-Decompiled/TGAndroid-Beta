package defpackage;
public abstract class jw6 {
    public static volatile ju3 a;
    public static volatile ju3 b;
    public static final ewe c = new Object();

    public static ju3 a() {
        if (b == null) {
            synchronized (jw6.class) {
                if (b == null) {
                    b = new ju3("mapIO", true);
                }
            }
        }
        return b;
    }

    public static ju3 b() {
        if (a == null) {
            synchronized (jw6.class) {
                if (a == null) {
                    a = new ju3("mapNetwork", true);
                }
            }
        }
        return a;
    }
}
