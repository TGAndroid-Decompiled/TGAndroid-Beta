package defpackage;
public final class rd9 {
    public static final rd9 a;
    public static final rd9 b;
    public static final rd9[] c;
    rd9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new rd9[]{r0, r1, r3, r5};
    }

    public static rd9 valueOf(String str) {
        return (rd9) Enum.valueOf(rd9.class, str);
    }

    public static rd9[] values() {
        return (rd9[]) c.clone();
    }
}
