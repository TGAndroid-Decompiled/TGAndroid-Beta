package defpackage;
public final class hrd {
    public static final hrd a;
    public static final hrd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new hrd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static hrd[] values() {
        return (hrd[]) b.clone();
    }
}
