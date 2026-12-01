package defpackage;
public final class mz9 {
    public static final mz9 a;
    public static final mz9 b;
    public static final mz9[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new mz9[]{r0, r1};
    }

    public static mz9 valueOf(String str) {
        return (mz9) Enum.valueOf(mz9.class, str);
    }

    public static mz9[] values() {
        return (mz9[]) c.clone();
    }
}
