package defpackage;
public final class jc9 {
    public static final jc9 a;
    public static final jc9 b;
    public static final jc9[] c;
    jc9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new jc9[]{r0, r1, r3, r5};
    }

    public static jc9 valueOf(String str) {
        return (jc9) Enum.valueOf(jc9.class, str);
    }

    public static jc9[] values() {
        return (jc9[]) c.clone();
    }
}
