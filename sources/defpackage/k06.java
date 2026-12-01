package defpackage;
public final class k06 {
    public static final k06[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    k06 EF5;

    public static k06 valueOf(String str) {
        return (k06) Enum.valueOf(k06.class, str);
    }

    public static k06[] values() {
        return (k06[]) a.clone();
    }
}
