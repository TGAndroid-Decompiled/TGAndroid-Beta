package defpackage;
public final class qz9 {
    public static final qz9 a;
    public static final qz9 b;
    public static final qz9[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new qz9[]{r0, r1};
    }

    public static qz9 valueOf(String str) {
        return (qz9) Enum.valueOf(qz9.class, str);
    }

    public static qz9[] values() {
        return (qz9[]) c.clone();
    }
}
