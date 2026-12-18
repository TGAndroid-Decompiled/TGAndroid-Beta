package defpackage;
public final class k5a {
    public static final k5a a;
    public static final k5a b;
    public static final k5a[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new k5a[]{r0, r1};
    }

    public static k5a valueOf(String str) {
        return (k5a) Enum.valueOf(k5a.class, str);
    }

    public static k5a[] values() {
        return (k5a[]) c.clone();
    }
}
