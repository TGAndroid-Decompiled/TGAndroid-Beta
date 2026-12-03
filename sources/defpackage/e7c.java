package defpackage;
public final class e7c {
    public static final e7c a;
    public static final e7c b;
    public static final e7c c;
    public static final e7c[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new e7c[]{r0, r1, r3};
    }

    public static e7c valueOf(String str) {
        return (e7c) Enum.valueOf(e7c.class, str);
    }

    public static e7c[] values() {
        return (e7c[]) d.clone();
    }
}
