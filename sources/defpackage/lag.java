package defpackage;
public final class lag {
    public static final lag a;
    public static final lag[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new lag[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static lag[] values() {
        return (lag[]) b.clone();
    }
}
