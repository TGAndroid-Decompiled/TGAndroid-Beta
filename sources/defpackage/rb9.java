package defpackage;
public final class rb9 {
    public static final rb9 a;
    public static final rb9 b;
    public static final rb9[] c;
    rb9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new rb9[]{r0, r1, r3, r5};
    }

    public static rb9 valueOf(String str) {
        return (rb9) Enum.valueOf(rb9.class, str);
    }

    public static rb9[] values() {
        return (rb9[]) c.clone();
    }
}
