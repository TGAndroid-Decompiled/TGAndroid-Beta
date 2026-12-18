package defpackage;
public final class c96 {
    public static final c96[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    c96 EF5;

    public static c96 valueOf(String str) {
        return (c96) Enum.valueOf(c96.class, str);
    }

    public static c96[] values() {
        return (c96[]) a.clone();
    }
}
