package defpackage;
public final class ka6 {
    public static final ka6[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    ka6 EF5;

    public static ka6 valueOf(String str) {
        return (ka6) Enum.valueOf(ka6.class, str);
    }

    public static ka6[] values() {
        return (ka6[]) a.clone();
    }
}
