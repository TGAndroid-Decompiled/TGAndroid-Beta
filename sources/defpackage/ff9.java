package defpackage;
public final class ff9 {
    public static final ff9 a;
    public static final ff9 b;
    public static final ff9[] c;
    ff9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new ff9[]{r0, r1, r3, r5};
    }

    public static ff9 valueOf(String str) {
        return (ff9) Enum.valueOf(ff9.class, str);
    }

    public static ff9[] values() {
        return (ff9[]) c.clone();
    }
}
