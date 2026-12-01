package defpackage;
public final class knb {
    public static final knb a;
    public static final knb b;
    public static final knb c;
    public static final knb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new knb[]{r0, r1, r3};
    }

    public static knb valueOf(String str) {
        return (knb) Enum.valueOf(knb.class, str);
    }

    public static knb[] values() {
        return (knb[]) d.clone();
    }
}
