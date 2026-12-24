package defpackage;
public final class p2b {
    public static final p2b a;
    public static final p2b b;
    public static final p2b[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new p2b[]{r0, r1};
    }

    public static p2b valueOf(String str) {
        return (p2b) Enum.valueOf(p2b.class, str);
    }

    public static p2b[] values() {
        return (p2b[]) c.clone();
    }
}
