package defpackage;
public final class mo9 {
    public static final mo9 a;
    public static final mo9 b;
    public static final mo9[] c;
    mo9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new mo9[]{r0, r1, r3, r5};
    }

    public static mo9 valueOf(String str) {
        return (mo9) Enum.valueOf(mo9.class, str);
    }

    public static mo9[] values() {
        return (mo9[]) c.clone();
    }
}
