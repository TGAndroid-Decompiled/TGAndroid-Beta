package defpackage;
public final class u3a {
    public static final u3a a;
    public static final u3a b;
    public static final u3a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new u3a[]{r0, r1};
    }

    public static u3a valueOf(String str) {
        return (u3a) Enum.valueOf(u3a.class, str);
    }

    public static u3a[] values() {
        return (u3a[]) c.clone();
    }
}
