package defpackage;
public final class un2 {
    public static final un2 a;
    public static final un2[] b;
    un2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new un2[]{r0, r1};
    }

    public static un2 valueOf(String str) {
        return (un2) Enum.valueOf(un2.class, str);
    }

    public static un2[] values() {
        return (un2[]) b.clone();
    }
}
