package defpackage;
public final class mu9 {
    public static final mu9 a;
    public static final mu9 b;
    public static final mu9 c;
    public static final mu9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new mu9[]{r0, r1, r3};
    }

    public static mu9 valueOf(String str) {
        return (mu9) Enum.valueOf(mu9.class, str);
    }

    public static mu9[] values() {
        return (mu9[]) d.clone();
    }
}
