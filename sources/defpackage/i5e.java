package defpackage;
public final class i5e {
    public static final i5e a;
    public static final i5e b;
    public static final i5e c;
    public static final i5e[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new i5e[]{r0, r1, r3};
    }

    public static i5e valueOf(String str) {
        return (i5e) Enum.valueOf(i5e.class, str);
    }

    public static i5e[] values() {
        return (i5e[]) d.clone();
    }
}
