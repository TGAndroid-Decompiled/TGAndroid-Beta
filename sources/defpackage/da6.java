package defpackage;
public final class da6 {
    public static final da6 a;
    public static final da6 b;
    public static final da6 c;
    public static final da6 d;
    public static final da6 e;
    public static final da6[] f;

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
        f = new da6[]{r0, r1, r3, r5, r7};
    }

    public static da6 valueOf(String str) {
        return (da6) Enum.valueOf(da6.class, str);
    }

    public static da6[] values() {
        return (da6[]) f.clone();
    }
}
