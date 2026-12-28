package defpackage;
public final class gkg {
    public static final gkg a;
    public static final gkg[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new gkg[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static gkg[] values() {
        return (gkg[]) b.clone();
    }
}
