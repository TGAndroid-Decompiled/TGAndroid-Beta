package defpackage;
public final class dk2 {
    public static final dk2 a;
    public static final dk2[] b;
    dk2 EF0;

    static {
        Enum r0 = new Enum("NONE", 0);
        Enum r1 = new Enum("ALL_JSON_OBJECTS", 1);
        ?? r3 = new Enum("POLYMORPHIC", 2);
        a = r3;
        b = new dk2[]{r0, r1, r3};
    }

    public static dk2 valueOf(String str) {
        return (dk2) Enum.valueOf(dk2.class, str);
    }

    public static dk2[] values() {
        return (dk2[]) b.clone();
    }
}
