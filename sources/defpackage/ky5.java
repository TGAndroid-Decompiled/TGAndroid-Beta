package defpackage;
public final class ky5 {
    public static final ky5[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    ky5 EF5;

    public static ky5 valueOf(String str) {
        return (ky5) Enum.valueOf(ky5.class, str);
    }

    public static ky5[] values() {
        return (ky5[]) a.clone();
    }
}
