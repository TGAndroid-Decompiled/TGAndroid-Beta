package defpackage;
public final class ek2 {
    public static final ek2 a;
    public static final ek2[] b;
    ek2 EF0;

    static {
        Enum r0 = new Enum("NONE", 0);
        Enum r1 = new Enum("ALL_JSON_OBJECTS", 1);
        ?? r3 = new Enum("POLYMORPHIC", 2);
        a = r3;
        b = new ek2[]{r0, r1, r3};
    }

    public static ek2 valueOf(String str) {
        return (ek2) Enum.valueOf(ek2.class, str);
    }

    public static ek2[] values() {
        return (ek2[]) b.clone();
    }
}
