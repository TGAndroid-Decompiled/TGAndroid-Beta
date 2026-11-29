package defpackage;
public final class su3 {
    public static final su3 a;
    public static final su3 b;
    public static final su3 c;
    public static final su3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new su3[]{r0, r1, r3};
    }

    public static su3 valueOf(String str) {
        return (su3) Enum.valueOf(su3.class, str);
    }

    public static su3[] values() {
        return (su3[]) d.clone();
    }
}
