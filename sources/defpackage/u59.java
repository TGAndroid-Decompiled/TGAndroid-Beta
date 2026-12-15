package defpackage;
public final class u59 {
    public static final u59 a;
    public static final u59[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new u59[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static u59 valueOf(String str) {
        return (u59) Enum.valueOf(u59.class, str);
    }

    public static u59[] values() {
        return (u59[]) b.clone();
    }
}
