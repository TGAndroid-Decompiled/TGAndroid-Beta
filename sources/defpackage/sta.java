package defpackage;
public final class sta {
    public static final sta a;
    public static final sta b;
    public static final sta[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new sta[]{r0, r1};
    }

    public static sta valueOf(String str) {
        return (sta) Enum.valueOf(sta.class, str);
    }

    public static sta[] values() {
        return (sta[]) c.clone();
    }
}
