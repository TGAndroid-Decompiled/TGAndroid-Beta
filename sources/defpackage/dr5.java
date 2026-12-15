package defpackage;
public final class dr5 {
    public static final dr5 a;
    public static final dr5 b;
    public static final dr5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new dr5[]{r0, r1};
    }

    public static dr5 valueOf(String str) {
        return (dr5) Enum.valueOf(dr5.class, str);
    }

    public static dr5[] values() {
        return (dr5[]) c.clone();
    }
}
