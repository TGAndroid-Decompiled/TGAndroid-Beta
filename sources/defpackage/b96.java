package defpackage;
public final class b96 {
    public static final b96[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    b96 EF5;

    public static b96 valueOf(String str) {
        return (b96) Enum.valueOf(b96.class, str);
    }

    public static b96[] values() {
        return (b96[]) a.clone();
    }
}
