package defpackage;
public final class lqa {
    public static final lqa a;
    public static final lqa b;
    public static final lqa[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new lqa[]{r0, r1};
    }

    public static lqa valueOf(String str) {
        return (lqa) Enum.valueOf(lqa.class, str);
    }

    public static lqa[] values() {
        return (lqa[]) c.clone();
    }
}
