package defpackage;
public final class nu9 {
    public static final nu9 a;
    public static final nu9 b;
    public static final nu9 c;
    public static final nu9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new nu9[]{r0, r1, r3};
    }

    public static nu9 valueOf(String str) {
        return (nu9) Enum.valueOf(nu9.class, str);
    }

    public static nu9[] values() {
        return (nu9[]) d.clone();
    }
}
