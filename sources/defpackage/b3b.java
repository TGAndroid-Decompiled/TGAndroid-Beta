package defpackage;
public final class b3b {
    public static final b3b a;
    public static final b3b b;
    public static final b3b[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new b3b[]{r0, r1};
    }

    public static b3b valueOf(String str) {
        return (b3b) Enum.valueOf(b3b.class, str);
    }

    public static b3b[] values() {
        return (b3b[]) c.clone();
    }
}
