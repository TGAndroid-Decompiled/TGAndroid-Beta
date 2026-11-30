package defpackage;
public final class nz5 {
    public static final nz5[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    nz5 EF5;

    public static nz5 valueOf(String str) {
        return (nz5) Enum.valueOf(nz5.class, str);
    }

    public static nz5[] values() {
        return (nz5[]) a.clone();
    }
}
