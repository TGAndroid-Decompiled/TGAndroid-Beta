package defpackage;
public final class cz9 {
    public static final cz9 a;
    public static final cz9 b;
    public static final cz9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new cz9[]{r0, r1};
    }

    public static cz9 valueOf(String str) {
        return (cz9) Enum.valueOf(cz9.class, str);
    }

    public static cz9[] values() {
        return (cz9[]) c.clone();
    }
}
