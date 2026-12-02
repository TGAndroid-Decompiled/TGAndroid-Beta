package defpackage;
public final class mo5 {
    public static final mo5 a;
    public static final mo5 b;
    public static final mo5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new mo5[]{r0, r1};
    }

    public static mo5 valueOf(String str) {
        return (mo5) Enum.valueOf(mo5.class, str);
    }

    public static mo5[] values() {
        return (mo5[]) c.clone();
    }
}
