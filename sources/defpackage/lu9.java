package defpackage;
public final class lu9 {
    public static final lu9 a;
    public static final lu9 b;
    public static final lu9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new lu9[]{r0, r1};
    }

    public static lu9 valueOf(String str) {
        return (lu9) Enum.valueOf(lu9.class, str);
    }

    public static lu9[] values() {
        return (lu9[]) c.clone();
    }
}
