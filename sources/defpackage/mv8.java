package defpackage;
public final class mv8 {
    public static final mv8 a;
    public static final mv8 b;
    public static final mv8 c;
    public static final mv8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new mv8[]{r0, r1, r3};
    }

    public static mv8 valueOf(String str) {
        return (mv8) Enum.valueOf(mv8.class, str);
    }

    public static mv8[] values() {
        return (mv8[]) d.clone();
    }
}
