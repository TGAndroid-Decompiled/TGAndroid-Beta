package defpackage;
public final class dq5 {
    public static final dq5 a;
    public static final dq5 b;
    public static final dq5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new dq5[]{r0, r1};
    }

    public static dq5 valueOf(String str) {
        return (dq5) Enum.valueOf(dq5.class, str);
    }

    public static dq5[] values() {
        return (dq5[]) c.clone();
    }
}
