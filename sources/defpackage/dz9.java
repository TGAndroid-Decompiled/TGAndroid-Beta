package defpackage;
public final class dz9 {
    public static final dz9 a;
    public static final dz9 b;
    public static final dz9 c;
    public static final dz9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new dz9[]{r0, r1, r3};
    }

    public static dz9 valueOf(String str) {
        return (dz9) Enum.valueOf(dz9.class, str);
    }

    public static dz9[] values() {
        return (dz9[]) d.clone();
    }
}
