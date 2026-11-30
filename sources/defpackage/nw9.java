package defpackage;
public final class nw9 {
    public static final nw9 a;
    public static final nw9 b;
    public static final nw9 c;
    public static final nw9[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new nw9[]{r0, r1, r3};
    }

    public static nw9 valueOf(String str) {
        return (nw9) Enum.valueOf(nw9.class, str);
    }

    public static nw9[] values() {
        return (nw9[]) d.clone();
    }
}
