package defpackage;
public final class e16 {
    public static final e16[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    e16 EF5;

    public static e16 valueOf(String str) {
        return (e16) Enum.valueOf(e16.class, str);
    }

    public static e16[] values() {
        return (e16[]) a.clone();
    }
}
