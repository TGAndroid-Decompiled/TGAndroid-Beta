package defpackage;
public final class f0a {
    public static final f0a a;
    public static final f0a b;
    public static final f0a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new f0a[]{r0, r1};
    }

    public static f0a valueOf(String str) {
        return (f0a) Enum.valueOf(f0a.class, str);
    }

    public static f0a[] values() {
        return (f0a[]) c.clone();
    }
}
