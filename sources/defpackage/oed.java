package defpackage;
public final class oed {
    public static final oed a;
    public static final oed[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new oed[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static oed[] values() {
        return (oed[]) b.clone();
    }
}
