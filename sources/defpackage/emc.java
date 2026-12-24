package defpackage;
public final class emc {
    public static final emc a;
    public static final emc b;
    public static final emc c;
    public static final emc[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new emc[]{r0, r1, r3};
    }

    public static emc valueOf(String str) {
        return (emc) Enum.valueOf(emc.class, str);
    }

    public static emc[] values() {
        return (emc[]) d.clone();
    }
}
