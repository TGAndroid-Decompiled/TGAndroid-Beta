package defpackage;
public final class fx8 {
    public static final fx8 a;
    public static final fx8 b;
    public static final fx8 c;
    public static final fx8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new fx8[]{r0, r1, r3};
    }

    public static fx8 valueOf(String str) {
        return (fx8) Enum.valueOf(fx8.class, str);
    }

    public static fx8[] values() {
        return (fx8[]) d.clone();
    }
}
