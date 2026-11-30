package defpackage;
public final class us9 {
    public static final us9 a;
    public static final us9 b;
    public static final us9 c;
    public static final us9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new us9[]{r0, r1, r3};
    }

    public static us9 valueOf(String str) {
        return (us9) Enum.valueOf(us9.class, str);
    }

    public static us9[] values() {
        return (us9[]) d.clone();
    }
}
