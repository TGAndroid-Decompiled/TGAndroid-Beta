package defpackage;
public final class gx9 {
    public static final gx9 a;
    public static final gx9 b;
    public static final gx9[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new gx9[]{r0, r1};
    }

    public static gx9 valueOf(String str) {
        return (gx9) Enum.valueOf(gx9.class, str);
    }

    public static gx9[] values() {
        return (gx9[]) c.clone();
    }
}
