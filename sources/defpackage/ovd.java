package defpackage;
public final class ovd {
    public static final ovd a;
    public static final ovd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ovd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ovd[] values() {
        return (ovd[]) b.clone();
    }
}
