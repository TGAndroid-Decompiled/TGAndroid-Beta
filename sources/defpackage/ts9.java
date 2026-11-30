package defpackage;
public final class ts9 {
    public static final ts9 a;
    public static final ts9 b;
    public static final ts9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new ts9[]{r0, r1};
    }

    public static ts9 valueOf(String str) {
        return (ts9) Enum.valueOf(ts9.class, str);
    }

    public static ts9[] values() {
        return (ts9[]) c.clone();
    }
}
