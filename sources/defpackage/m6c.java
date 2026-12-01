package defpackage;
public final class m6c {
    public static final m6c a;
    public static final m6c b;
    public static final m6c c;
    public static final m6c[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new m6c[]{r0, r1, r3};
    }

    public static m6c valueOf(String str) {
        return (m6c) Enum.valueOf(m6c.class, str);
    }

    public static m6c[] values() {
        return (m6c[]) d.clone();
    }
}
