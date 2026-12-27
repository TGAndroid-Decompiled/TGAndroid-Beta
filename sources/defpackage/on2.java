package defpackage;
public final class on2 {
    public static final on2 a;
    public static final on2[] b;
    on2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new on2[]{r0, r1};
    }

    public static on2 valueOf(String str) {
        return (on2) Enum.valueOf(on2.class, str);
    }

    public static on2[] values() {
        return (on2[]) b.clone();
    }
}
