package defpackage;
public final class dqd {
    public static final dqd a;
    public static final dqd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new dqd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static dqd[] values() {
        return (dqd[]) b.clone();
    }
}
