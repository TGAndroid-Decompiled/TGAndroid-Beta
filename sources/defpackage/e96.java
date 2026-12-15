package defpackage;
public final class e96 {
    public static final e96[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    e96 EF5;

    public static e96 valueOf(String str) {
        return (e96) Enum.valueOf(e96.class, str);
    }

    public static e96[] values() {
        return (e96[]) a.clone();
    }
}
