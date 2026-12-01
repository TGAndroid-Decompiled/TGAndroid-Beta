package defpackage;
public final class dr8 {
    public static final dr8 a;
    public static final dr8 b;
    public static final dr8 c;
    public static final dr8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new dr8[]{r0, r1, r3};
    }

    public static dr8 valueOf(String str) {
        return (dr8) Enum.valueOf(dr8.class, str);
    }

    public static dr8[] values() {
        return (dr8[]) d.clone();
    }
}
