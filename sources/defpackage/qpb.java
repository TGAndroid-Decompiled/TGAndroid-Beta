package defpackage;
public final class qpb {
    public static final qpb a;
    public static final qpb b;
    public static final qpb c;
    public static final qpb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new qpb[]{r0, r1, r3};
    }

    public static qpb valueOf(String str) {
        return (qpb) Enum.valueOf(qpb.class, str);
    }

    public static qpb[] values() {
        return (qpb[]) d.clone();
    }
}
