package defpackage;
public final class jf6 {
    public static final jf6[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    jf6 EF5;

    public static jf6 valueOf(String str) {
        return (jf6) Enum.valueOf(jf6.class, str);
    }

    public static jf6[] values() {
        return (jf6[]) a.clone();
    }
}
