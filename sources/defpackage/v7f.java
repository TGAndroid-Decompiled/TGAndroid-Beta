package defpackage;
public final class v7f {
    public static final v7f a;
    public static final v7f b;
    public static final v7f c;
    public static final v7f[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new v7f[]{r0, r1, r3};
    }

    public static v7f valueOf(String str) {
        return (v7f) Enum.valueOf(v7f.class, str);
    }

    public static v7f[] values() {
        return (v7f[]) d.clone();
    }
}
