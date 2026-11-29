package defpackage;
public final class egd {
    public static final egd a;
    public static final egd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new egd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static egd[] values() {
        return (egd[]) b.clone();
    }
}
