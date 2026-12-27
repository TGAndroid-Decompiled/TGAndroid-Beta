package defpackage;
public final class il {
    public static final il a;
    public static final il b;
    public static final il[] c;

    static {
        ?? r0 = new Enum("STARS", 0);
        a = r0;
        ?? r1 = new Enum("TON", 1);
        b = r1;
        c = new il[]{r0, r1};
    }

    public static il valueOf(String str) {
        return (il) Enum.valueOf(il.class, str);
    }

    public static il[] values() {
        return (il[]) c.clone();
    }
}
