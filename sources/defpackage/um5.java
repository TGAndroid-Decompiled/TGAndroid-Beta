package defpackage;
public final class um5 {
    public static final um5 a;
    public static final um5 b;
    public static final um5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new um5[]{r0, r1};
    }

    public static um5 valueOf(String str) {
        return (um5) Enum.valueOf(um5.class, str);
    }

    public static um5[] values() {
        return (um5[]) c.clone();
    }
}
