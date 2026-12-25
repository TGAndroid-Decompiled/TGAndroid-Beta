package defpackage;
public final class p1b {
    public static final p1b a;
    public static final p1b b;
    public static final p1b[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new p1b[]{r0, r1};
    }

    public static p1b valueOf(String str) {
        return (p1b) Enum.valueOf(p1b.class, str);
    }

    public static p1b[] values() {
        return (p1b[]) c.clone();
    }
}
