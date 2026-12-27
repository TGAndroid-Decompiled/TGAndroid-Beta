package defpackage;
public final class h2b {
    public static final h2b a;
    public static final h2b b;
    public static final h2b[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new h2b[]{r0, r1};
    }

    public static h2b valueOf(String str) {
        return (h2b) Enum.valueOf(h2b.class, str);
    }

    public static h2b[] values() {
        return (h2b[]) c.clone();
    }
}
