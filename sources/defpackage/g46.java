package defpackage;
public final class g46 {
    public static final g46[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    g46 EF5;

    public static g46 valueOf(String str) {
        return (g46) Enum.valueOf(g46.class, str);
    }

    public static g46[] values() {
        return (g46[]) a.clone();
    }
}
