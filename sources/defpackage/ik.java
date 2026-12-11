package defpackage;
public final class ik {
    public static final ik a;
    public static final ik b;
    public static final ik[] c;

    static {
        ?? r0 = new Enum("STARS", 0);
        a = r0;
        ?? r1 = new Enum("TON", 1);
        b = r1;
        c = new ik[]{r0, r1};
    }

    public static ik valueOf(String str) {
        return (ik) Enum.valueOf(ik.class, str);
    }

    public static ik[] values() {
        return (ik[]) c.clone();
    }
}
