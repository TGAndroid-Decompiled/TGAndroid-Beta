package defpackage;
public final class p56 {
    public static final p56[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    p56 EF5;

    public static p56 valueOf(String str) {
        return (p56) Enum.valueOf(p56.class, str);
    }

    public static p56[] values() {
        return (p56[]) a.clone();
    }
}
