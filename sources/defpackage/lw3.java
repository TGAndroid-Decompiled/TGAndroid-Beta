package defpackage;
public final class lw3 {
    public static final lw3 a;
    public static final lw3 b;
    public static final lw3 c;
    public static final lw3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new lw3[]{r0, r1, r3};
    }

    public static lw3 valueOf(String str) {
        return (lw3) Enum.valueOf(lw3.class, str);
    }

    public static lw3[] values() {
        return (lw3[]) d.clone();
    }
}
