package defpackage;
public final class rqa {
    public static final rqa a;
    public static final rqa b;
    public static final rqa[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new rqa[]{r0, r1};
    }

    public static rqa valueOf(String str) {
        return (rqa) Enum.valueOf(rqa.class, str);
    }

    public static rqa[] values() {
        return (rqa[]) c.clone();
    }
}
