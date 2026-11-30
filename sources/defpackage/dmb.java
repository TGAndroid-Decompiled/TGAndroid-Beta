package defpackage;
public final class dmb {
    public static final dmb a;
    public static final dmb b;
    public static final dmb c;
    public static final dmb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new dmb[]{r0, r1, r3};
    }

    public static dmb valueOf(String str) {
        return (dmb) Enum.valueOf(dmb.class, str);
    }

    public static dmb[] values() {
        return (dmb[]) d.clone();
    }
}
