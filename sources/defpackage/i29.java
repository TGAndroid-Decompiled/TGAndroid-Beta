package defpackage;
public final class i29 {
    public static final i29 a;
    public static final i29 b;
    public static final i29 c;
    public static final i29[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new i29[]{r0, r1, r3};
    }

    public static i29 valueOf(String str) {
        return (i29) Enum.valueOf(i29.class, str);
    }

    public static i29[] values() {
        return (i29[]) d.clone();
    }
}
