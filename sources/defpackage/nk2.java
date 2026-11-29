package defpackage;
public final class nk2 {
    public static final nk2 a;
    public static final nk2[] b;
    nk2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new nk2[]{r0, r1};
    }

    public static nk2 valueOf(String str) {
        return (nk2) Enum.valueOf(nk2.class, str);
    }

    public static nk2[] values() {
        return (nk2[]) b.clone();
    }
}
