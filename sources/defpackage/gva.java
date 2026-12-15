package defpackage;
public final class gva {
    public static final gva a;
    public static final gva b;
    public static final gva[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new gva[]{r0, r1};
    }

    public static gva valueOf(String str) {
        return (gva) Enum.valueOf(gva.class, str);
    }

    public static gva[] values() {
        return (gva[]) c.clone();
    }
}
