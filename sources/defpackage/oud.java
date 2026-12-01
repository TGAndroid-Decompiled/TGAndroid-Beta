package defpackage;
public final class oud {
    public static final oud a;
    public static final oud[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new oud[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static oud[] values() {
        return (oud[]) b.clone();
    }
}
