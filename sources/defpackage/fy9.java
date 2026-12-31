package defpackage;
public final class fy9 {
    public static final fy9 a;
    public static final fy9 b;
    public static final fy9 c;
    public static final fy9[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new fy9[]{r0, r1, r3};
    }

    public static fy9 valueOf(String str) {
        return (fy9) Enum.valueOf(fy9.class, str);
    }

    public static fy9[] values() {
        return (fy9[]) d.clone();
    }
}
