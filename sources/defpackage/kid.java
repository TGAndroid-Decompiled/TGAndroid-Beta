package defpackage;
public final class kid {
    public static final kid a;
    public static final kid[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new kid[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static kid[] values() {
        return (kid[]) b.clone();
    }
}
