package defpackage;
public final class t36 {
    public static final t36[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    t36 EF5;

    public static t36 valueOf(String str) {
        return (t36) Enum.valueOf(t36.class, str);
    }

    public static t36[] values() {
        return (t36[]) a.clone();
    }
}
