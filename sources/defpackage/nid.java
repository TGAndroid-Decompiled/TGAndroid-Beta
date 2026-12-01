package defpackage;
public final class nid {
    public static final nid a;
    public static final nid[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new nid[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static nid[] values() {
        return (nid[]) b.clone();
    }
}
