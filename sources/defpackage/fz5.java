package defpackage;
public final class fz5 {
    public static final fz5[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    fz5 EF5;

    public static fz5 valueOf(String str) {
        return (fz5) Enum.valueOf(fz5.class, str);
    }

    public static fz5[] values() {
        return (fz5[]) a.clone();
    }
}
