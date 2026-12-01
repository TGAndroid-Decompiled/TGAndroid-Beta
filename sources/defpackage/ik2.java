package defpackage;
public final class ik2 {
    public static final ik2 a;
    public static final ik2[] b;
    ik2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new ik2[]{r0, r1};
    }

    public static ik2 valueOf(String str) {
        return (ik2) Enum.valueOf(ik2.class, str);
    }

    public static ik2[] values() {
        return (ik2[]) b.clone();
    }
}
