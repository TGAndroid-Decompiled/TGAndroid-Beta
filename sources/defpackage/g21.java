package defpackage;
public final class g21 {
    public static final g21 a;
    public static final g21 b;
    public static final g21 c;
    public static final g21[] d;

    static {
        ?? r0 = new Enum("SUSPEND", 0);
        a = r0;
        ?? r1 = new Enum("DROP_OLDEST", 1);
        b = r1;
        ?? r3 = new Enum("DROP_LATEST", 2);
        c = r3;
        d = new g21[]{r0, r1, r3};
    }

    public static g21 valueOf(String str) {
        return (g21) Enum.valueOf(g21.class, str);
    }

    public static g21[] values() {
        return (g21[]) d.clone();
    }
}
