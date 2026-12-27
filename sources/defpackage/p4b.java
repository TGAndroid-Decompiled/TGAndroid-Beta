package defpackage;
public final class p4b {
    public static final p4b a;
    public static final p4b b;
    public static final p4b[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new p4b[]{r0, r1};
    }

    public static p4b valueOf(String str) {
        return (p4b) Enum.valueOf(p4b.class, str);
    }

    public static p4b[] values() {
        return (p4b[]) c.clone();
    }
}
