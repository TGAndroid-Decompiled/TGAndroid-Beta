package defpackage;
public final class c8e {
    public static final c8e a;
    public static final c8e[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new c8e[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static c8e[] values() {
        return (c8e[]) b.clone();
    }
}
