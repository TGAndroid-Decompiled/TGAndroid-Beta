package defpackage;
public final class v4a {
    public static final v4a a;
    public static final v4a b;
    public static final v4a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new v4a[]{r0, r1};
    }

    public static v4a valueOf(String str) {
        return (v4a) Enum.valueOf(v4a.class, str);
    }

    public static v4a[] values() {
        return (v4a[]) c.clone();
    }
}
