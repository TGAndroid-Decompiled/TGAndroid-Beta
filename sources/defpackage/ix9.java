package defpackage;
public final class ix9 {
    public static final ix9 a;
    public static final ix9 b;
    public static final ix9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new ix9[]{r0, r1};
    }

    public static ix9 valueOf(String str) {
        return (ix9) Enum.valueOf(ix9.class, str);
    }

    public static ix9[] values() {
        return (ix9[]) c.clone();
    }
}
