package defpackage;
public final class nbe {
    public static final nbe a;
    public static final nbe[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new nbe[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static nbe[] values() {
        return (nbe[]) b.clone();
    }
}
