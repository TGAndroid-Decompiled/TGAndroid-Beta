package defpackage;
public final class l1c {
    public static final l1c a;
    public static final l1c b;
    public static final l1c c;
    public static final l1c[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new l1c[]{r0, r1, r3};
    }

    public static l1c valueOf(String str) {
        return (l1c) Enum.valueOf(l1c.class, str);
    }

    public static l1c[] values() {
        return (l1c[]) d.clone();
    }
}
