package defpackage;
public final class nz9 {
    public static final nz9 a;
    public static final nz9 b;
    public static final nz9 c;
    public static final nz9[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new nz9[]{r0, r1, r3};
    }

    public static nz9 valueOf(String str) {
        return (nz9) Enum.valueOf(nz9.class, str);
    }

    public static nz9[] values() {
        return (nz9[]) d.clone();
    }
}
