package defpackage;
public final class u16 {
    public static final u16[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    u16 EF5;

    public static u16 valueOf(String str) {
        return (u16) Enum.valueOf(u16.class, str);
    }

    public static u16[] values() {
        return (u16[]) a.clone();
    }
}
