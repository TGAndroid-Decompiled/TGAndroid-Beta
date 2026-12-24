package defpackage;
public final class rf6 {
    public static final rf6[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    rf6 EF5;

    public static rf6 valueOf(String str) {
        return (rf6) Enum.valueOf(rf6.class, str);
    }

    public static rf6[] values() {
        return (rf6[]) a.clone();
    }
}
