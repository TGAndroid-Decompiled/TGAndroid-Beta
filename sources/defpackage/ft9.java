package defpackage;
public final class ft9 {
    public static final ft9 a;
    public static final ft9 b;
    public static final ft9 c;
    public static final ft9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new ft9[]{r0, r1, r3};
    }

    public static ft9 valueOf(String str) {
        return (ft9) Enum.valueOf(ft9.class, str);
    }

    public static ft9[] values() {
        return (ft9[]) d.clone();
    }
}
