package defpackage;
public final class q0c {
    public static final q0c a;
    public static final q0c b;
    public static final q0c c;
    public static final q0c[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new q0c[]{r0, r1, r3};
    }

    public static q0c valueOf(String str) {
        return (q0c) Enum.valueOf(q0c.class, str);
    }

    public static q0c[] values() {
        return (q0c[]) d.clone();
    }
}
