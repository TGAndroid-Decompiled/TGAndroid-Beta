package defpackage;
public final class dw9 {
    public static final dw9 a;
    public static final dw9 b;
    public static final dw9 c;
    public static final dw9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new dw9[]{r0, r1, r3};
    }

    public static dw9 valueOf(String str) {
        return (dw9) Enum.valueOf(dw9.class, str);
    }

    public static dw9[] values() {
        return (dw9[]) d.clone();
    }
}
