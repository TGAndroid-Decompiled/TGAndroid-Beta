package defpackage;
public final class msb {
    public static final msb a;
    public static final msb b;
    public static final msb c;
    public static final msb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new msb[]{r0, r1, r3};
    }

    public static msb valueOf(String str) {
        return (msb) Enum.valueOf(msb.class, str);
    }

    public static msb[] values() {
        return (msb[]) d.clone();
    }
}
