package defpackage;
public final class g16 {
    public static final g16[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    g16 EF5;

    public static g16 valueOf(String str) {
        return (g16) Enum.valueOf(g16.class, str);
    }

    public static g16[] values() {
        return (g16[]) a.clone();
    }
}
