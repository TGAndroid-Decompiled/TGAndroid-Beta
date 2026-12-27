package defpackage;
public final class ca6 {
    public static final ca6[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    ca6 EF5;

    public static ca6 valueOf(String str) {
        return (ca6) Enum.valueOf(ca6.class, str);
    }

    public static ca6[] values() {
        return (ca6[]) a.clone();
    }
}
