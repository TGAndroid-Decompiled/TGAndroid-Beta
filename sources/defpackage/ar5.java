package defpackage;
public final class ar5 {
    public static final ar5 a;
    public static final ar5 b;
    public static final ar5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new ar5[]{r0, r1};
    }

    public static ar5 valueOf(String str) {
        return (ar5) Enum.valueOf(ar5.class, str);
    }

    public static ar5[] values() {
        return (ar5[]) c.clone();
    }
}
