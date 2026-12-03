package defpackage;
public final class lo5 {
    public static final lo5 a;
    public static final lo5 b;
    public static final lo5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new lo5[]{r0, r1};
    }

    public static lo5 valueOf(String str) {
        return (lo5) Enum.valueOf(lo5.class, str);
    }

    public static lo5[] values() {
        return (lo5[]) c.clone();
    }
}
