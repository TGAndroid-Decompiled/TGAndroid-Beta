package defpackage;
public abstract class sr6 {
    public static volatile xr3 a;
    public static volatile xr3 b;
    public static final eyf c = new eyf((byte) 16);

    public static xr3 a() {
        if (b == null) {
            synchronized (sr6.class) {
                if (b == null) {
                    b = new xr3("mapIO", true);
                }
            }
        }
        return b;
    }

    public static xr3 b() {
        if (a == null) {
            synchronized (sr6.class) {
                if (a == null) {
                    a = new xr3("mapNetwork", true);
                }
            }
        }
        return a;
    }
}
