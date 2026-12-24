package defpackage;
public final class rae {
    public static final rae a;
    public static final rae[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new rae[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static rae[] values() {
        return (rae[]) b.clone();
    }
}
