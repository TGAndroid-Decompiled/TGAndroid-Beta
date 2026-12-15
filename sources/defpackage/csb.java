package defpackage;
public final class csb {
    public static final csb a;
    public static final csb b;
    public static final csb c;
    public static final csb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new csb[]{r0, r1, r3};
    }

    public static csb valueOf(String str) {
        return (csb) Enum.valueOf(csb.class, str);
    }

    public static csb[] values() {
        return (csb[]) d.clone();
    }
}
