package defpackage;
public final class k66 {
    public static final k66[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    k66 EF5;

    public static k66 valueOf(String str) {
        return (k66) Enum.valueOf(k66.class, str);
    }

    public static k66[] values() {
        return (k66[]) a.clone();
    }
}
