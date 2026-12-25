package defpackage;
public final class ozd {
    public static final ozd a;
    public static final ozd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ozd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ozd[] values() {
        return (ozd[]) b.clone();
    }
}
