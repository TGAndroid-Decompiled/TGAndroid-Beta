package defpackage;
public final class bg9 {
    public static final bg9 a;
    public static final bg9 b;
    public static final bg9[] c;
    bg9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new bg9[]{r0, r1, r3, r5};
    }

    public static bg9 valueOf(String str) {
        return (bg9) Enum.valueOf(bg9.class, str);
    }

    public static bg9[] values() {
        return (bg9[]) c.clone();
    }
}
