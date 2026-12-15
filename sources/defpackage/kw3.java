package defpackage;
public final class kw3 {
    public static final kw3 a;
    public static final kw3 b;
    public static final kw3 c;
    public static final kw3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new kw3[]{r0, r1, r3};
    }

    public static kw3 valueOf(String str) {
        return (kw3) Enum.valueOf(kw3.class, str);
    }

    public static kw3[] values() {
        return (kw3[]) d.clone();
    }
}
