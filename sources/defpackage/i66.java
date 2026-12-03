package defpackage;
public final class i66 {
    public static final i66[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    i66 EF5;

    public static i66 valueOf(String str) {
        return (i66) Enum.valueOf(i66.class, str);
    }

    public static i66[] values() {
        return (i66[]) a.clone();
    }
}
