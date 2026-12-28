package defpackage;
public final class if9 {
    public static final if9 a;
    public static final if9 b;
    public static final if9[] c;
    if9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new if9[]{r0, r1, r3, r5};
    }

    public static if9 valueOf(String str) {
        return (if9) Enum.valueOf(if9.class, str);
    }

    public static if9[] values() {
        return (if9[]) c.clone();
    }
}
