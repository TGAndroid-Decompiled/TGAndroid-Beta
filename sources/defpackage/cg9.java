package defpackage;
public final class cg9 {
    public static final cg9 a;
    public static final cg9 b;
    public static final cg9[] c;
    cg9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new cg9[]{r0, r1, r3, r5};
    }

    public static cg9 valueOf(String str) {
        return (cg9) Enum.valueOf(cg9.class, str);
    }

    public static cg9[] values() {
        return (cg9[]) c.clone();
    }
}
