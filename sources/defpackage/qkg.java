package defpackage;
public final class qkg {
    public static final qkg a;
    public static final qkg[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new qkg[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static qkg[] values() {
        return (qkg[]) b.clone();
    }
}
