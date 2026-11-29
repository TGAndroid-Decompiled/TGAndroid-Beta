package defpackage;
public final class aqd {
    public static final aqd a;
    public static final aqd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new aqd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static aqd[] values() {
        return (aqd[]) b.clone();
    }
}
