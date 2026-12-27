package defpackage;
public final class o4b {
    public static final o4b a;
    public static final o4b b;
    public static final o4b[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new o4b[]{r0, r1};
    }

    public static o4b valueOf(String str) {
        return (o4b) Enum.valueOf(o4b.class, str);
    }

    public static o4b[] values() {
        return (o4b[]) c.clone();
    }
}
