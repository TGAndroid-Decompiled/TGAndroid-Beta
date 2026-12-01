package defpackage;
public final class gnb {
    public static final gnb a;
    public static final gnb b;
    public static final gnb c;
    public static final gnb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new gnb[]{r0, r1, r3};
    }

    public static gnb valueOf(String str) {
        return (gnb) Enum.valueOf(gnb.class, str);
    }

    public static gnb[] values() {
        return (gnb[]) d.clone();
    }
}
