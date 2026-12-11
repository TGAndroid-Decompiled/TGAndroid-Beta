package defpackage;
public final class n9c {
    public static final n9c a;
    public static final n9c b;
    public static final n9c c;
    public static final n9c[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new n9c[]{r0, r1, r3};
    }

    public static n9c valueOf(String str) {
        return (n9c) Enum.valueOf(n9c.class, str);
    }

    public static n9c[] values() {
        return (n9c[]) d.clone();
    }
}
