package defpackage;
public final class ur9 {
    public static final ur9 a;
    public static final ur9 b;
    public static final ur9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new ur9[]{r0, r1};
    }

    public static ur9 valueOf(String str) {
        return (ur9) Enum.valueOf(ur9.class, str);
    }

    public static ur9[] values() {
        return (ur9[]) c.clone();
    }
}
