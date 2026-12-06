package defpackage;
public final class al2 {
    public static final al2 a;
    public static final al2[] b;
    al2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new al2[]{r0, r1};
    }

    public static al2 valueOf(String str) {
        return (al2) Enum.valueOf(al2.class, str);
    }

    public static al2[] values() {
        return (al2[]) b.clone();
    }
}
