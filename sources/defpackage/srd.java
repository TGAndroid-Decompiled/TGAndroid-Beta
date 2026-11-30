package defpackage;
public final class srd {
    public static final srd a;
    public static final srd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new srd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static srd[] values() {
        return (srd[]) b.clone();
    }
}
