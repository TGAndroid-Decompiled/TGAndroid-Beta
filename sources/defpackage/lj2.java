package defpackage;
public final class lj2 {
    public static final lj2 a;
    public static final lj2[] b;
    lj2 EF0;

    static {
        Enum r0 = new Enum("NONE", 0);
        Enum r1 = new Enum("ALL_JSON_OBJECTS", 1);
        ?? r3 = new Enum("POLYMORPHIC", 2);
        a = r3;
        b = new lj2[]{r0, r1, r3};
    }

    public static lj2 valueOf(String str) {
        return (lj2) Enum.valueOf(lj2.class, str);
    }

    public static lj2[] values() {
        return (lj2[]) b.clone();
    }
}
