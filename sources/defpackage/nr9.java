package defpackage;
public final class nr9 {
    public static final nr9 a;
    public static final nr9 b;
    public static final nr9 c;
    public static final nr9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new nr9[]{r0, r1, r3};
    }

    public static nr9 valueOf(String str) {
        return (nr9) Enum.valueOf(nr9.class, str);
    }

    public static nr9[] values() {
        return (nr9[]) d.clone();
    }
}
