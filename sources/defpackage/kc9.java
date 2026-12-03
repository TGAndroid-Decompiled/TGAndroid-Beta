package defpackage;
public final class kc9 {
    public static final kc9 a;
    public static final kc9 b;
    public static final kc9[] c;
    kc9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new kc9[]{r0, r1, r3, r5};
    }

    public static kc9 valueOf(String str) {
        return (kc9) Enum.valueOf(kc9.class, str);
    }

    public static kc9[] values() {
        return (kc9[]) c.clone();
    }
}
