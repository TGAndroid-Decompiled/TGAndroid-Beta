package defpackage;
public final class ox9 {
    public static final ox9 a;
    public static final ox9 b;
    public static final ox9[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new ox9[]{r0, r1};
    }

    public static ox9 valueOf(String str) {
        return (ox9) Enum.valueOf(ox9.class, str);
    }

    public static ox9[] values() {
        return (ox9[]) c.clone();
    }
}
