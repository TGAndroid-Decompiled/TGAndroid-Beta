package defpackage;
public final class mv3 {
    public static final mv3 a;
    public static final mv3 b;
    public static final mv3 c;
    public static final mv3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new mv3[]{r0, r1, r3};
    }

    public static mv3 valueOf(String str) {
        return (mv3) Enum.valueOf(mv3.class, str);
    }

    public static mv3[] values() {
        return (mv3[]) d.clone();
    }
}
