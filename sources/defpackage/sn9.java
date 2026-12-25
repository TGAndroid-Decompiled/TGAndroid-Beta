package defpackage;
public final class sn9 {
    public static final sn9 a;
    public static final sn9 b;
    public static final sn9[] c;
    sn9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new sn9[]{r0, r1, r3, r5};
    }

    public static sn9 valueOf(String str) {
        return (sn9) Enum.valueOf(sn9.class, str);
    }

    public static sn9[] values() {
        return (sn9[]) c.clone();
    }
}
