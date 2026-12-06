package defpackage;
public final class fk9 {
    public static final fk9 a;
    public static final fk9 b;
    public static final fk9 c;
    public static final fk9[] d;

    static {
        ?? r0 = new Enum("BY_PRICE", 0);
        a = r0;
        ?? r1 = new Enum("BY_DATE", 1);
        b = r1;
        ?? r3 = new Enum("BY_NUMBER", 2);
        c = r3;
        d = new fk9[]{r0, r1, r3};
    }

    public static fk9 valueOf(String str) {
        return (fk9) Enum.valueOf(fk9.class, str);
    }

    public static fk9[] values() {
        return (fk9[]) d.clone();
    }
}
