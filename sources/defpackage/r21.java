package defpackage;
public final class r21 {
    public static final r21 a;
    public static final r21 b;
    public static final r21 c;
    public static final r21[] d;

    static {
        ?? r0 = new Enum("SUSPEND", 0);
        a = r0;
        ?? r1 = new Enum("DROP_OLDEST", 1);
        b = r1;
        ?? r3 = new Enum("DROP_LATEST", 2);
        c = r3;
        d = new r21[]{r0, r1, r3};
    }

    public static r21 valueOf(String str) {
        return (r21) Enum.valueOf(r21.class, str);
    }

    public static r21[] values() {
        return (r21[]) d.clone();
    }
}
