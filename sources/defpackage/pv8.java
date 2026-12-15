package defpackage;
public final class pv8 {
    public static final pv8 a;
    public static final pv8 b;
    public static final pv8 c;
    public static final pv8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new pv8[]{r0, r1, r3};
    }

    public static pv8 valueOf(String str) {
        return (pv8) Enum.valueOf(pv8.class, str);
    }

    public static pv8[] values() {
        return (pv8[]) d.clone();
    }
}
