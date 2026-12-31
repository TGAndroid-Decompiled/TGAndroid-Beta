package defpackage;
public final class nj2 {
    public static final nj2 a;
    public static final nj2[] b;
    nj2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new nj2[]{r0, r1};
    }

    public static nj2 valueOf(String str) {
        return (nj2) Enum.valueOf(nj2.class, str);
    }

    public static nj2[] values() {
        return (nj2[]) b.clone();
    }
}
