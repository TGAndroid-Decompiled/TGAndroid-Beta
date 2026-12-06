package defpackage;
public final class cw9 {
    public static final cw9 a;
    public static final cw9 b;
    public static final cw9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new cw9[]{r0, r1};
    }

    public static cw9 valueOf(String str) {
        return (cw9) Enum.valueOf(cw9.class, str);
    }

    public static cw9[] values() {
        return (cw9[]) c.clone();
    }
}
