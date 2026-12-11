package defpackage;
public final class tra {
    public static final tra a;
    public static final tra b;
    public static final tra[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new tra[]{r0, r1};
    }

    public static tra valueOf(String str) {
        return (tra) Enum.valueOf(tra.class, str);
    }

    public static tra[] values() {
        return (tra[]) c.clone();
    }
}
