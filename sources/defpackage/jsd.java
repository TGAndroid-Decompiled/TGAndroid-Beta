package defpackage;
public final class jsd {
    public static final jsd a;
    public static final jsd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new jsd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static jsd[] values() {
        return (jsd[]) b.clone();
    }
}
