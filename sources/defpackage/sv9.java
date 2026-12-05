package defpackage;
public final class sv9 {
    public static final sv9 a;
    public static final sv9 b;
    public static final sv9 c;
    public static final sv9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new sv9[]{r0, r1, r3};
    }

    public static sv9 valueOf(String str) {
        return (sv9) Enum.valueOf(sv9.class, str);
    }

    public static sv9[] values() {
        return (sv9[]) d.clone();
    }
}
