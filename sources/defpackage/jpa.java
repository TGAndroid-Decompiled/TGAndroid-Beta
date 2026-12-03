package defpackage;
public final class jpa {
    public static final jpa a;
    public static final jpa b;
    public static final jpa[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new jpa[]{r0, r1};
    }

    public static jpa valueOf(String str) {
        return (jpa) Enum.valueOf(jpa.class, str);
    }

    public static jpa[] values() {
        return (jpa[]) c.clone();
    }
}
