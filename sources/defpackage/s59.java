package defpackage;
public final class s59 {
    public static final s59 a;
    public static final s59[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new s59[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static s59 valueOf(String str) {
        return (s59) Enum.valueOf(s59.class, str);
    }

    public static s59[] values() {
        return (s59[]) b.clone();
    }
}
