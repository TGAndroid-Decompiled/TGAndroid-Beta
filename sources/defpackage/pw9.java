package defpackage;
public final class pw9 {
    public static final pw9 a;
    public static final pw9 b;
    public static final pw9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new pw9[]{r0, r1};
    }

    public static pw9 valueOf(String str) {
        return (pw9) Enum.valueOf(pw9.class, str);
    }

    public static pw9[] values() {
        return (pw9[]) c.clone();
    }
}
