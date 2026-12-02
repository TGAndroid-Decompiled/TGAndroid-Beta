package defpackage;
public final class mu9 {
    public static final mu9 a;
    public static final mu9 b;
    public static final mu9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new mu9[]{r0, r1};
    }

    public static mu9 valueOf(String str) {
        return (mu9) Enum.valueOf(mu9.class, str);
    }

    public static mu9[] values() {
        return (mu9[]) c.clone();
    }
}
