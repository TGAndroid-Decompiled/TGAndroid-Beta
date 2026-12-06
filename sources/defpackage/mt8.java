package defpackage;
public final class mt8 {
    public static final mt8 a;
    public static final mt8 b;
    public static final mt8 c;
    public static final mt8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new mt8[]{r0, r1, r3};
    }

    public static mt8 valueOf(String str) {
        return (mt8) Enum.valueOf(mt8.class, str);
    }

    public static mt8[] values() {
        return (mt8[]) d.clone();
    }
}
