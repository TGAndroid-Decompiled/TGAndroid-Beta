package defpackage;
public final class ae9 {
    public static final ae9 a;
    public static final ae9 b;
    public static final ae9[] c;
    ae9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new ae9[]{r0, r1, r3, r5};
    }

    public static ae9 valueOf(String str) {
        return (ae9) Enum.valueOf(ae9.class, str);
    }

    public static ae9[] values() {
        return (ae9[]) c.clone();
    }
}
