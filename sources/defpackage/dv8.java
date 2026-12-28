package defpackage;
public final class dv8 {
    public static final dv8 a;
    public static final dv8 b;
    public static final dv8 c;
    public static final dv8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new dv8[]{r0, r1, r3};
    }

    public static dv8 valueOf(String str) {
        return (dv8) Enum.valueOf(dv8.class, str);
    }

    public static dv8[] values() {
        return (dv8[]) d.clone();
    }
}
