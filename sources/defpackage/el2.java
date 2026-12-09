package defpackage;
public final class el2 {
    public static final el2 a;
    public static final el2[] b;
    el2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new el2[]{r0, r1};
    }

    public static el2 valueOf(String str) {
        return (el2) Enum.valueOf(el2.class, str);
    }

    public static el2[] values() {
        return (el2[]) b.clone();
    }
}
