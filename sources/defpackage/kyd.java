package defpackage;
public final class kyd {
    public static final kyd a;
    public static final kyd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new kyd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static kyd[] values() {
        return (kyd[]) b.clone();
    }
}
