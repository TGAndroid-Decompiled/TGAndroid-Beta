package defpackage;
public final class rv3 {
    public static final rv3 a;
    public static final rv3 b;
    public static final rv3 c;
    public static final rv3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new rv3[]{r0, r1, r3};
    }

    public static rv3 valueOf(String str) {
        return (rv3) Enum.valueOf(rv3.class, str);
    }

    public static rv3[] values() {
        return (rv3[]) d.clone();
    }
}
