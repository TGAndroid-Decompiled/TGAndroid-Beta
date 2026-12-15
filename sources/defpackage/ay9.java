package defpackage;
public final class ay9 {
    public static final ay9 a;
    public static final ay9 b;
    public static final ay9 c;
    public static final ay9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new ay9[]{r0, r1, r3};
    }

    public static ay9 valueOf(String str) {
        return (ay9) Enum.valueOf(ay9.class, str);
    }

    public static ay9[] values() {
        return (ay9[]) d.clone();
    }
}
