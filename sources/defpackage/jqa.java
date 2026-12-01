package defpackage;
public final class jqa {
    public static final jqa a;
    public static final jqa b;
    public static final jqa[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new jqa[]{r0, r1};
    }

    public static jqa valueOf(String str) {
        return (jqa) Enum.valueOf(jqa.class, str);
    }

    public static jqa[] values() {
        return (jqa[]) c.clone();
    }
}
