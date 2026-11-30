package defpackage;
public final class pj2 {
    public static final pj2 a;
    public static final pj2[] b;
    pj2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new pj2[]{r0, r1};
    }

    public static pj2 valueOf(String str) {
        return (pj2) Enum.valueOf(pj2.class, str);
    }

    public static pj2[] values() {
        return (pj2[]) b.clone();
    }
}
