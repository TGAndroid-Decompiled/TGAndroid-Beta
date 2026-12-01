package defpackage;
public final class ksd {
    public static final ksd a;
    public static final ksd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ksd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ksd[] values() {
        return (ksd[]) b.clone();
    }
}
