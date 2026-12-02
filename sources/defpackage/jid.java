package defpackage;
public final class jid {
    public static final jid a;
    public static final jid[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new jid[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static jid[] values() {
        return (jid[]) b.clone();
    }
}
