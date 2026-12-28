package defpackage;
public final class h96 {
    public static final h96[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    h96 EF5;

    public static h96 valueOf(String str) {
        return (h96) Enum.valueOf(h96.class, str);
    }

    public static h96[] values() {
        return (h96[]) a.clone();
    }
}
