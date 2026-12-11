package defpackage;
public final class d86 {
    public static final d86[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    d86 EF5;

    public static d86 valueOf(String str) {
        return (d86) Enum.valueOf(d86.class, str);
    }

    public static d86[] values() {
        return (d86[]) a.clone();
    }
}
