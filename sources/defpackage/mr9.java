package defpackage;
public final class mr9 {
    public static final mr9 a;
    public static final mr9 b;
    public static final mr9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new mr9[]{r0, r1};
    }

    public static mr9 valueOf(String str) {
        return (mr9) Enum.valueOf(mr9.class, str);
    }

    public static mr9[] values() {
        return (mr9[]) c.clone();
    }
}
