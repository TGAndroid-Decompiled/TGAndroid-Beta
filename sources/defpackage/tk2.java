package defpackage;
public final class tk2 {
    public static final tk2 a;
    public static final tk2[] b;
    tk2 EF0;

    static {
        Enum r0 = new Enum("NONE", 0);
        Enum r1 = new Enum("ALL_JSON_OBJECTS", 1);
        ?? r3 = new Enum("POLYMORPHIC", 2);
        a = r3;
        b = new tk2[]{r0, r1, r3};
    }

    public static tk2 valueOf(String str) {
        return (tk2) Enum.valueOf(tk2.class, str);
    }

    public static tk2[] values() {
        return (tk2[]) b.clone();
    }
}
