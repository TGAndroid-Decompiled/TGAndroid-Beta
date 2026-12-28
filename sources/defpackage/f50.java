package defpackage;
public final class f50 {
    public static final f50 a;
    public static final f50 b;
    public static final f50[] c;

    static {
        ?? r0 = new Enum("DISABLED", 0);
        a = r0;
        ?? r1 = new Enum("RNNOISE", 1);
        b = r1;
        c = new f50[]{r0, r1};
    }

    public static f50 valueOf(String str) {
        return (f50) Enum.valueOf(f50.class, str);
    }

    public static f50[] values() {
        return (f50[]) c.clone();
    }
}
