package defpackage;
public final class ru3 {
    public static final ru3 a;
    public static final ru3 b;
    public static final ru3 c;
    public static final ru3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new ru3[]{r0, r1, r3};
    }

    public static ru3 valueOf(String str) {
        return (ru3) Enum.valueOf(ru3.class, str);
    }

    public static ru3[] values() {
        return (ru3[]) d.clone();
    }
}
