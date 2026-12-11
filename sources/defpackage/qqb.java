package defpackage;
public final class qqb {
    public static final qqb a;
    public static final qqb b;
    public static final qqb c;
    public static final qqb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new qqb[]{r0, r1, r3};
    }

    public static qqb valueOf(String str) {
        return (qqb) Enum.valueOf(qqb.class, str);
    }

    public static qqb[] values() {
        return (qqb[]) d.clone();
    }
}
