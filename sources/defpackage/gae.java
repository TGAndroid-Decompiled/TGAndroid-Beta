package defpackage;
public final class gae {
    public static final gae a;
    public static final gae[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new gae[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static gae[] values() {
        return (gae[]) b.clone();
    }
}
