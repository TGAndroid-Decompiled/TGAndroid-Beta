package defpackage;
public final class lud {
    public static final lud a;
    public static final lud[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new lud[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static lud[] values() {
        return (lud[]) b.clone();
    }
}
