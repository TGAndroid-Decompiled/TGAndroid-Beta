package defpackage;
public final class psb {
    public static final psb a;
    public static final psb b;
    public static final psb c;
    public static final psb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new psb[]{r0, r1, r3};
    }

    public static psb valueOf(String str) {
        return (psb) Enum.valueOf(psb.class, str);
    }

    public static psb[] values() {
        return (psb[]) d.clone();
    }
}
