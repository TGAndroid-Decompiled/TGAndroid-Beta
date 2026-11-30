package defpackage;
public final class sfd {
    public static final sfd a;
    public static final sfd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new sfd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static sfd[] values() {
        return (sfd[]) b.clone();
    }
}
