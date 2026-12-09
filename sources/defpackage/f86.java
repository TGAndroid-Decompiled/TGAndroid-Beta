package defpackage;
public final class f86 {
    public static final f86[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    f86 EF5;

    public static f86 valueOf(String str) {
        return (f86) Enum.valueOf(f86.class, str);
    }

    public static f86[] values() {
        return (f86[]) a.clone();
    }
}
