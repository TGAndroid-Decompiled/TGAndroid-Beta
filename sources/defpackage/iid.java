package defpackage;
public final class iid {
    public static final iid a;
    public static final iid[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new iid[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static iid[] values() {
        return (iid[]) b.clone();
    }
}
