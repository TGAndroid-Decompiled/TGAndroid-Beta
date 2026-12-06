package defpackage;
public final class dkd {
    public static final dkd a;
    public static final dkd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new dkd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static dkd[] values() {
        return (dkd[]) b.clone();
    }
}
