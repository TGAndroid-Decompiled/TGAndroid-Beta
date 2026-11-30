package defpackage;
public final class gy2 {
    public static final gy2 a;
    public static final gy2 b;
    public static final gy2[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new gy2[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static gy2 valueOf(String str) {
        return (gy2) Enum.valueOf(gy2.class, str);
    }

    public static gy2[] values() {
        return (gy2[]) c.clone();
    }
}
