package defpackage;
public final class uo8 {
    public static final uo8 a;
    public static final uo8 b;
    public static final uo8 c;
    public static final uo8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new uo8[]{r0, r1, r3};
    }

    public static uo8 valueOf(String str) {
        return (uo8) Enum.valueOf(uo8.class, str);
    }

    public static uo8[] values() {
        return (uo8[]) d.clone();
    }
}
