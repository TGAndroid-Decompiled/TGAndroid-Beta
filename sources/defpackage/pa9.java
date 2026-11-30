package defpackage;
public final class pa9 {
    public static final pa9 a;
    public static final pa9 b;
    public static final pa9[] c;
    pa9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new pa9[]{r0, r1, r3, r5};
    }

    public static pa9 valueOf(String str) {
        return (pa9) Enum.valueOf(pa9.class, str);
    }

    public static pa9[] values() {
        return (pa9[]) c.clone();
    }
}
