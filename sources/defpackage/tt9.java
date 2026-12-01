package defpackage;
public final class tt9 {
    public static final tt9 a;
    public static final tt9 b;
    public static final tt9 c;
    public static final tt9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new tt9[]{r0, r1, r3};
    }

    public static tt9 valueOf(String str) {
        return (tt9) Enum.valueOf(tt9.class, str);
    }

    public static tt9[] values() {
        return (tt9[]) d.clone();
    }
}
