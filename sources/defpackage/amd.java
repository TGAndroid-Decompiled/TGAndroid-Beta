package defpackage;
public final class amd {
    public static final amd a;
    public static final amd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new amd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static amd[] values() {
        return (amd[]) b.clone();
    }
}
