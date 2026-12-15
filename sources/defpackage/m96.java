package defpackage;
public final class m96 {
    public static final m96 a;
    public static final m96 b;
    public static final m96 c;
    public static final m96 d;
    public static final m96 e;
    public static final m96[] f;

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
        f = new m96[]{r0, r1, r3, r5, r7};
    }

    public static m96 valueOf(String str) {
        return (m96) Enum.valueOf(m96.class, str);
    }

    public static m96[] values() {
        return (m96[]) f.clone();
    }
}
