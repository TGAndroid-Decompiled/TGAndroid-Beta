package defpackage;
public final class ava {
    public static final ava a;
    public static final ava b;
    public static final ava[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new ava[]{r0, r1};
    }

    public static ava valueOf(String str) {
        return (ava) Enum.valueOf(ava.class, str);
    }

    public static ava[] values() {
        return (ava[]) c.clone();
    }
}
