package defpackage;
public final class eq5 {
    public static final eq5 a;
    public static final eq5 b;
    public static final eq5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new eq5[]{r0, r1};
    }

    public static eq5 valueOf(String str) {
        return (eq5) Enum.valueOf(eq5.class, str);
    }

    public static eq5[] values() {
        return (eq5[]) c.clone();
    }
}
