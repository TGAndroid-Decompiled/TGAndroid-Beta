package defpackage;
public final class j99 {
    public static final j99 a;
    public static final j99 b;
    public static final j99[] c;
    j99 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new j99[]{r0, r1, r3, r5};
    }

    public static j99 valueOf(String str) {
        return (j99) Enum.valueOf(j99.class, str);
    }

    public static j99[] values() {
        return (j99[]) c.clone();
    }
}
