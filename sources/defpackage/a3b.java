package defpackage;
public final class a3b {
    public static final a3b a;
    public static final a3b b;
    public static final a3b[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new a3b[]{r0, r1};
    }

    public static a3b valueOf(String str) {
        return (a3b) Enum.valueOf(a3b.class, str);
    }

    public static a3b[] values() {
        return (a3b[]) c.clone();
    }
}
