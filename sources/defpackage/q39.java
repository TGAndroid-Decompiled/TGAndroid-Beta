package defpackage;
public final class q39 {
    public static final q39 a;
    public static final q39 b;
    public static final q39 c;
    public static final q39[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new q39[]{r0, r1, r3};
    }

    public static q39 valueOf(String str) {
        return (q39) Enum.valueOf(q39.class, str);
    }

    public static q39[] values() {
        return (q39[]) d.clone();
    }
}
