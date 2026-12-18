package defpackage;
public final class tm2 {
    public static final tm2 a;
    public static final tm2[] b;
    tm2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new tm2[]{r0, r1};
    }

    public static tm2 valueOf(String str) {
        return (tm2) Enum.valueOf(tm2.class, str);
    }

    public static tm2[] values() {
        return (tm2[]) b.clone();
    }
}
