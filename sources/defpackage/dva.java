package defpackage;
public final class dva {
    public static final dva a;
    public static final dva b;
    public static final dva[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new dva[]{r0, r1};
    }

    public static dva valueOf(String str) {
        return (dva) Enum.valueOf(dva.class, str);
    }

    public static dva[] values() {
        return (dva[]) c.clone();
    }
}
