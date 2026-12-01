package defpackage;
public final class o56 {
    public static final o56[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    o56 EF5;

    public static o56 valueOf(String str) {
        return (o56) Enum.valueOf(o56.class, str);
    }

    public static o56[] values() {
        return (o56[]) a.clone();
    }
}
