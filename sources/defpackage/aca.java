package defpackage;
public final class aca {
    public static final aca a;
    public static final aca b;
    public static final aca c;
    public static final aca[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new aca[]{r0, r1, r3};
    }

    public static aca valueOf(String str) {
        return (aca) Enum.valueOf(aca.class, str);
    }

    public static aca[] values() {
        return (aca[]) d.clone();
    }
}
