package defpackage;
public final class j46 {
    public static final j46[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    j46 EF5;

    public static j46 valueOf(String str) {
        return (j46) Enum.valueOf(j46.class, str);
    }

    public static j46[] values() {
        return (j46[]) a.clone();
    }
}
