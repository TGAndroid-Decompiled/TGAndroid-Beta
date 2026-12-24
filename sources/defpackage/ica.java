package defpackage;
public final class ica {
    public static final ica a;
    public static final ica b;
    public static final ica c;
    public static final ica[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new ica[]{r0, r1, r3};
    }

    public static ica valueOf(String str) {
        return (ica) Enum.valueOf(ica.class, str);
    }

    public static ica[] values() {
        return (ica[]) d.clone();
    }
}
