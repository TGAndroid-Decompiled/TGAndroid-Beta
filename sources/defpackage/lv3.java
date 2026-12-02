package defpackage;
public final class lv3 {
    public static final lv3 a;
    public static final lv3 b;
    public static final lv3 c;
    public static final lv3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new lv3[]{r0, r1, r3};
    }

    public static lv3 valueOf(String str) {
        return (lv3) Enum.valueOf(lv3.class, str);
    }

    public static lv3[] values() {
        return (lv3[]) d.clone();
    }
}
