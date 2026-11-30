package defpackage;
public final class ri2 {
    public static final ri2 a;
    public static final ri2[] b;
    ri2 EF0;

    static {
        Enum r0 = new Enum("NONE", 0);
        Enum r1 = new Enum("ALL_JSON_OBJECTS", 1);
        ?? r3 = new Enum("POLYMORPHIC", 2);
        a = r3;
        b = new ri2[]{r0, r1, r3};
    }

    public static ri2 valueOf(String str) {
        return (ri2) Enum.valueOf(ri2.class, str);
    }

    public static ri2[] values() {
        return (ri2[]) b.clone();
    }
}
