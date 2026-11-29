package defpackage;
public final class s99 {
    public static final s99 a;
    public static final s99 b;
    public static final s99[] c;
    s99 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new s99[]{r0, r1, r3, r5};
    }

    public static s99 valueOf(String str) {
        return (s99) Enum.valueOf(s99.class, str);
    }

    public static s99[] values() {
        return (s99[]) c.clone();
    }
}
