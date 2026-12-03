package defpackage;
public final class ni9 {
    public static final ni9 a;
    public static final ni9 b;
    public static final ni9 c;
    public static final ni9[] d;

    static {
        ?? r0 = new Enum("BY_PRICE", 0);
        a = r0;
        ?? r1 = new Enum("BY_DATE", 1);
        b = r1;
        ?? r3 = new Enum("BY_NUMBER", 2);
        c = r3;
        d = new ni9[]{r0, r1, r3};
    }

    public static ni9 valueOf(String str) {
        return (ni9) Enum.valueOf(ni9.class, str);
    }

    public static ni9[] values() {
        return (ni9[]) d.clone();
    }
}
