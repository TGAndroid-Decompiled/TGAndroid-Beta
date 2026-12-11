package defpackage;
public final class tv3 {
    public static final tv3 a;
    public static final tv3 b;
    public static final tv3 c;
    public static final tv3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new tv3[]{r0, r1, r3};
    }

    public static tv3 valueOf(String str) {
        return (tv3) Enum.valueOf(tv3.class, str);
    }

    public static tv3[] values() {
        return (tv3[]) d.clone();
    }
}
