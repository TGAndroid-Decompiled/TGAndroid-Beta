package defpackage;
public final class ao5 {
    public static final ao5 a;
    public static final ao5 b;
    public static final ao5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new ao5[]{r0, r1};
    }

    public static ao5 valueOf(String str) {
        return (ao5) Enum.valueOf(ao5.class, str);
    }

    public static ao5[] values() {
        return (ao5[]) c.clone();
    }
}
