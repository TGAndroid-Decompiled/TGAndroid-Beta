package defpackage;
public final class ona {
    public static final ona a;
    public static final ona b;
    public static final ona[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new ona[]{r0, r1};
    }

    public static ona valueOf(String str) {
        return (ona) Enum.valueOf(ona.class, str);
    }

    public static ona[] values() {
        return (ona[]) c.clone();
    }
}
