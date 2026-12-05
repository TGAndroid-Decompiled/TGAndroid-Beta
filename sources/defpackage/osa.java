package defpackage;
public final class osa {
    public static final osa a;
    public static final osa b;
    public static final osa[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new osa[]{r0, r1};
    }

    public static osa valueOf(String str) {
        return (osa) Enum.valueOf(osa.class, str);
    }

    public static osa[] values() {
        return (osa[]) c.clone();
    }
}
