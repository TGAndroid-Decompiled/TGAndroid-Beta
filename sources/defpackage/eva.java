package defpackage;
public final class eva {
    public static final eva a;
    public static final eva b;
    public static final eva[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new eva[]{r0, r1};
    }

    public static eva valueOf(String str) {
        return (eva) Enum.valueOf(eva.class, str);
    }

    public static eva[] values() {
        return (eva[]) c.clone();
    }
}
