package defpackage;
public final class mna {
    public static final mna a;
    public static final mna b;
    public static final mna[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new mna[]{r0, r1};
    }

    public static mna valueOf(String str) {
        return (mna) Enum.valueOf(mna.class, str);
    }

    public static mna[] values() {
        return (mna[]) c.clone();
    }
}
