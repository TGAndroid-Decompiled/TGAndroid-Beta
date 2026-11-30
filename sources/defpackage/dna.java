package defpackage;
public final class dna {
    public static final dna a;
    public static final dna b;
    public static final dna[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new dna[]{r0, r1};
    }

    public static dna valueOf(String str) {
        return (dna) Enum.valueOf(dna.class, str);
    }

    public static dna[] values() {
        return (dna[]) c.clone();
    }
}
