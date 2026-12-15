package defpackage;
public final class nbc {
    public static final nbc a;
    public static final nbc b;
    public static final nbc c;
    public static final nbc[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new nbc[]{r0, r1, r3};
    }

    public static nbc valueOf(String str) {
        return (nbc) Enum.valueOf(nbc.class, str);
    }

    public static nbc[] values() {
        return (nbc[]) d.clone();
    }
}
