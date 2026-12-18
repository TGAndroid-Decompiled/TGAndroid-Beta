package defpackage;
public final class uaa {
    public static final uaa a;
    public static final uaa b;
    public static final uaa c;
    public static final uaa[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new uaa[]{r0, r1, r3};
    }

    public static uaa valueOf(String str) {
        return (uaa) Enum.valueOf(uaa.class, str);
    }

    public static uaa[] values() {
        return (uaa[]) d.clone();
    }
}
