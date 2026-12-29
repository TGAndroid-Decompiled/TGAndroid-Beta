package defpackage;
public final class aog {
    public static final aog a;
    public static final aog[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new aog[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static aog[] values() {
        return (aog[]) b.clone();
    }
}
