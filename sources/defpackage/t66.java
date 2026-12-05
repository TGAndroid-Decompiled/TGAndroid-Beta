package defpackage;
public final class t66 {
    public static final t66[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    t66 EF5;

    public static t66 valueOf(String str) {
        return (t66) Enum.valueOf(t66.class, str);
    }

    public static t66[] values() {
        return (t66[]) a.clone();
    }
}
