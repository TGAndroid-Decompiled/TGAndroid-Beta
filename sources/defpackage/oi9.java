package defpackage;
public final class oi9 {
    public static final oi9 a;
    public static final oi9 b;
    public static final oi9 c;
    public static final oi9[] d;

    static {
        ?? r0 = new Enum("BY_PRICE", 0);
        a = r0;
        ?? r1 = new Enum("BY_DATE", 1);
        b = r1;
        ?? r3 = new Enum("BY_NUMBER", 2);
        c = r3;
        d = new oi9[]{r0, r1, r3};
    }

    public static oi9 valueOf(String str) {
        return (oi9) Enum.valueOf(oi9.class, str);
    }

    public static oi9[] values() {
        return (oi9[]) d.clone();
    }
}
