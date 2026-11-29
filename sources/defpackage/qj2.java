package defpackage;
public final class qj2 {
    public static final qj2 a;
    public static final qj2[] b;
    qj2 EF0;

    static {
        Enum r0 = new Enum("NONE", 0);
        Enum r1 = new Enum("ALL_JSON_OBJECTS", 1);
        ?? r3 = new Enum("POLYMORPHIC", 2);
        a = r3;
        b = new qj2[]{r0, r1, r3};
    }

    public static qj2 valueOf(String str) {
        return (qj2) Enum.valueOf(qj2.class, str);
    }

    public static qj2[] values() {
        return (qj2[]) b.clone();
    }
}
