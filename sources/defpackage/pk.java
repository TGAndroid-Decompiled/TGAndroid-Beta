package defpackage;
public final class pk {
    public static final pk a;
    public static final pk b;
    public static final pk[] c;

    static {
        ?? r0 = new Enum("STARS", 0);
        a = r0;
        ?? r1 = new Enum("TON", 1);
        b = r1;
        c = new pk[]{r0, r1};
    }

    public static pk valueOf(String str) {
        return (pk) Enum.valueOf(pk.class, str);
    }

    public static pk[] values() {
        return (pk[]) c.clone();
    }
}
