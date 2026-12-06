package defpackage;
public final class era {
    public static final era a;
    public static final era b;
    public static final era[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new era[]{r0, r1};
    }

    public static era valueOf(String str) {
        return (era) Enum.valueOf(era.class, str);
    }

    public static era[] values() {
        return (era[]) c.clone();
    }
}
