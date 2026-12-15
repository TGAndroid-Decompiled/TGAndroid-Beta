package defpackage;
public final class v36 {
    public static final v36[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    v36 EF5;

    public static v36 valueOf(String str) {
        return (v36) Enum.valueOf(v36.class, str);
    }

    public static v36[] values() {
        return (v36[]) a.clone();
    }
}
