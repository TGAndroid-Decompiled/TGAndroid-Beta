package defpackage;
public final class l06 {
    public static final l06[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    l06 EF5;

    public static l06 valueOf(String str) {
        return (l06) Enum.valueOf(l06.class, str);
    }

    public static l06[] values() {
        return (l06[]) a.clone();
    }
}
