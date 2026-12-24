package defpackage;
public final class k3e {
    public static final k3e a;
    public static final k3e[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new k3e[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static k3e[] values() {
        return (k3e[]) b.clone();
    }
}
