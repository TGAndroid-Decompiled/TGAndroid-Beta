package defpackage;
public final class r2c {
    public static final r2c a;
    public static final r2c b;
    public static final r2c c;
    public static final r2c[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new r2c[]{r0, r1, r3};
    }

    public static r2c valueOf(String str) {
        return (r2c) Enum.valueOf(r2c.class, str);
    }

    public static r2c[] values() {
        return (r2c[]) d.clone();
    }
}
