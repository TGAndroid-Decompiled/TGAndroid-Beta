package defpackage;
public final class or5 {
    public static final or5 a;
    public static final or5 b;
    public static final or5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new or5[]{r0, r1};
    }

    public static or5 valueOf(String str) {
        return (or5) Enum.valueOf(or5.class, str);
    }

    public static or5[] values() {
        return (or5[]) c.clone();
    }
}
