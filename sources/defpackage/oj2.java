package defpackage;
public final class oj2 {
    public static final oj2 a;
    public static final oj2[] b;
    oj2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new oj2[]{r0, r1};
    }

    public static oj2 valueOf(String str) {
        return (oj2) Enum.valueOf(oj2.class, str);
    }

    public static oj2[] values() {
        return (oj2[]) b.clone();
    }
}
