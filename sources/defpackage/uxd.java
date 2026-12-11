package defpackage;
public final class uxd {
    public static final uxd a;
    public static final uxd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new uxd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static uxd[] values() {
        return (uxd[]) b.clone();
    }
}
