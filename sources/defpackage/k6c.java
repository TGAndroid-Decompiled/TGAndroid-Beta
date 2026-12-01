package defpackage;
public final class k6c {
    public static final k6c a;
    public static final k6c b;
    public static final k6c c;
    public static final k6c[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new k6c[]{r0, r1, r3};
    }

    public static k6c valueOf(String str) {
        return (k6c) Enum.valueOf(k6c.class, str);
    }

    public static k6c[] values() {
        return (k6c[]) d.clone();
    }
}
