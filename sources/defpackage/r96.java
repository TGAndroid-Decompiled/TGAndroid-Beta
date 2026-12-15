package defpackage;
public final class r96 {
    public static final r96 a;
    public static final r96 b;
    public static final r96 c;
    public static final r96 d;
    public static final r96 e;
    public static final r96[] f;

    static {
        ?? r0 = new Enum("DESTROYED", 0);
        a = r0;
        ?? r1 = new Enum("INITIALIZED", 1);
        b = r1;
        ?? r3 = new Enum("CREATED", 2);
        c = r3;
        ?? r5 = new Enum("STARTED", 3);
        d = r5;
        ?? r7 = new Enum("RESUMED", 4);
        e = r7;
        f = new r96[]{r0, r1, r3, r5, r7};
    }

    public static r96 valueOf(String str) {
        return (r96) Enum.valueOf(r96.class, str);
    }

    public static r96[] values() {
        return (r96[]) f.clone();
    }
}
