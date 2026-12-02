package defpackage;
public final class f16 {
    public static final f16[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    f16 EF5;

    public static f16 valueOf(String str) {
        return (f16) Enum.valueOf(f16.class, str);
    }

    public static f16[] values() {
        return (f16[]) a.clone();
    }
}
