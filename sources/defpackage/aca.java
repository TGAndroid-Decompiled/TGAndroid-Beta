package defpackage;
public final class aca {
    public static final aca a;
    public static final aca b;
    public static final aca[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new aca[]{r0, r1};
    }

    public static aca valueOf(String str) {
        return (aca) Enum.valueOf(aca.class, str);
    }

    public static aca[] values() {
        return (aca[]) c.clone();
    }
}
