package defpackage;
public final class eg9 {
    public static final eg9 a;
    public static final eg9 b;
    public static final eg9[] c;
    eg9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new eg9[]{r0, r1, r3, r5};
    }

    public static eg9 valueOf(String str) {
        return (eg9) Enum.valueOf(eg9.class, str);
    }

    public static eg9[] values() {
        return (eg9[]) c.clone();
    }
}
