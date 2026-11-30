package defpackage;
public final class cq8 {
    public static final cq8 a;
    public static final cq8 b;
    public static final cq8 c;
    public static final cq8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new cq8[]{r0, r1, r3};
    }

    public static cq8 valueOf(String str) {
        return (cq8) Enum.valueOf(cq8.class, str);
    }

    public static cq8[] values() {
        return (cq8[]) d.clone();
    }
}
