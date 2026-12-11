package defpackage;
public final class ju8 {
    public static final ju8 a;
    public static final ju8 b;
    public static final ju8 c;
    public static final ju8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new ju8[]{r0, r1, r3};
    }

    public static ju8 valueOf(String str) {
        return (ju8) Enum.valueOf(ju8.class, str);
    }

    public static ju8[] values() {
        return (ju8[]) d.clone();
    }
}
