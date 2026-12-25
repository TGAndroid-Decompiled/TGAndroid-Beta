package defpackage;
public final class ha6 {
    public static final ha6[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    ha6 EF5;

    public static ha6 valueOf(String str) {
        return (ha6) Enum.valueOf(ha6.class, str);
    }

    public static ha6[] values() {
        return (ha6[]) a.clone();
    }
}
