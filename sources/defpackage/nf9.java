package defpackage;
public final class nf9 {
    public static final nf9 a;
    public static final nf9 b;
    public static final nf9 c;
    public static final nf9[] d;

    static {
        ?? r0 = new Enum("BY_PRICE", 0);
        a = r0;
        ?? r1 = new Enum("BY_DATE", 1);
        b = r1;
        ?? r3 = new Enum("BY_NUMBER", 2);
        c = r3;
        d = new nf9[]{r0, r1, r3};
    }

    public static nf9 valueOf(String str) {
        return (nf9) Enum.valueOf(nf9.class, str);
    }

    public static nf9[] values() {
        return (nf9[]) d.clone();
    }
}
