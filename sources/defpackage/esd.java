package defpackage;
public final class esd {
    public static final esd a;
    public static final esd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new esd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static esd[] values() {
        return (esd[]) b.clone();
    }
}
