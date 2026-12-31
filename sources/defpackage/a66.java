package defpackage;
public final class a66 {
    public static final a66[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    a66 EF5;

    public static a66 valueOf(String str) {
        return (a66) Enum.valueOf(a66.class, str);
    }

    public static a66[] values() {
        return (a66[]) a.clone();
    }
}
