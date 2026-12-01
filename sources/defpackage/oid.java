package defpackage;
public final class oid {
    public static final oid a;
    public static final oid[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new oid[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static oid[] values() {
        return (oid[]) b.clone();
    }
}
