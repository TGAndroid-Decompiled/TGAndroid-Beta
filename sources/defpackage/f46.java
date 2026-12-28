package defpackage;
public final class f46 {
    public static final f46[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    f46 EF5;

    public static f46 valueOf(String str) {
        return (f46) Enum.valueOf(f46.class, str);
    }

    public static f46[] values() {
        return (f46[]) a.clone();
    }
}
