package defpackage;
public final class tt3 {
    public static final tt3 a;
    public static final tt3 b;
    public static final tt3 c;
    public static final tt3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new tt3[]{r0, r1, r3};
    }

    public static tt3 valueOf(String str) {
        return (tt3) Enum.valueOf(tt3.class, str);
    }

    public static tt3[] values() {
        return (tt3[]) d.clone();
    }
}
