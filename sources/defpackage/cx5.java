package defpackage;
public final class cx5 {
    public static final cx5 a;
    public static final cx5 b;
    public static final cx5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new cx5[]{r0, r1};
    }

    public static cx5 valueOf(String str) {
        return (cx5) Enum.valueOf(cx5.class, str);
    }

    public static cx5[] values() {
        return (cx5[]) c.clone();
    }
}
