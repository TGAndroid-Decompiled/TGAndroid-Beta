package defpackage;
public final class uqb {
    public static final uqb a;
    public static final uqb b;
    public static final uqb c;
    public static final uqb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new uqb[]{r0, r1, r3};
    }

    public static uqb valueOf(String str) {
        return (uqb) Enum.valueOf(uqb.class, str);
    }

    public static uqb[] values() {
        return (uqb[]) d.clone();
    }
}
