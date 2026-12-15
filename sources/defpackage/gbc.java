package defpackage;
public final class gbc {
    public static final gbc a;
    public static final gbc b;
    public static final gbc c;
    public static final gbc[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new gbc[]{r0, r1, r3};
    }

    public static gbc valueOf(String str) {
        return (gbc) Enum.valueOf(gbc.class, str);
    }

    public static gbc[] values() {
        return (gbc[]) d.clone();
    }
}
