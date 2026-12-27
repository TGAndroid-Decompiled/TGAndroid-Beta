package defpackage;
public final class r6a {
    public static final r6a a;
    public static final r6a b;
    public static final r6a[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new r6a[]{r0, r1};
    }

    public static r6a valueOf(String str) {
        return (r6a) Enum.valueOf(r6a.class, str);
    }

    public static r6a[] values() {
        return (r6a[]) c.clone();
    }
}
