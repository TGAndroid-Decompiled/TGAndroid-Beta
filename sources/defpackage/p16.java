package defpackage;
public final class p16 {
    public static final p16[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    p16 EF5;

    public static p16 valueOf(String str) {
        return (p16) Enum.valueOf(p16.class, str);
    }

    public static p16[] values() {
        return (p16[]) a.clone();
    }
}
