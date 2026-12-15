package defpackage;
public final class c96 {
    public static final c96[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    c96 EF5;

    public static c96 valueOf(String str) {
        return (c96) Enum.valueOf(c96.class, str);
    }

    public static c96[] values() {
        return (c96[]) a.clone();
    }
}
