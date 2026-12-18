package defpackage;
public final class b1b {
    public static final b1b a;
    public static final b1b b;
    public static final b1b[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new b1b[]{r0, r1};
    }

    public static b1b valueOf(String str) {
        return (b1b) Enum.valueOf(b1b.class, str);
    }

    public static b1b[] values() {
        return (b1b[]) c.clone();
    }
}
