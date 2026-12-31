package defpackage;
public final class pb9 {
    public static final pb9 a;
    public static final pb9 b;
    public static final pb9[] c;
    pb9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new pb9[]{r0, r1, r3, r5};
    }

    public static pb9 valueOf(String str) {
        return (pb9) Enum.valueOf(pb9.class, str);
    }

    public static pb9[] values() {
        return (pb9[]) c.clone();
    }
}
