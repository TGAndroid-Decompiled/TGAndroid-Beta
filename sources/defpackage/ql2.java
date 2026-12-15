package defpackage;
public final class ql2 {
    public static final ql2 a;
    public static final ql2[] b;
    ql2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new ql2[]{r0, r1};
    }

    public static ql2 valueOf(String str) {
        return (ql2) Enum.valueOf(ql2.class, str);
    }

    public static ql2[] values() {
        return (ql2[]) b.clone();
    }
}
