package defpackage;
public final class afd {
    public static final afd a;
    public static final afd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new afd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static afd[] values() {
        return (afd[]) b.clone();
    }
}
