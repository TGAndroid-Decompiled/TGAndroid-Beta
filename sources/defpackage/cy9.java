package defpackage;
public final class cy9 {
    public static final cy9 a;
    public static final cy9 b;
    public static final cy9 c;
    public static final cy9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new cy9[]{r0, r1, r3};
    }

    public static cy9 valueOf(String str) {
        return (cy9) Enum.valueOf(cy9.class, str);
    }

    public static cy9[] values() {
        return (cy9[]) d.clone();
    }
}
