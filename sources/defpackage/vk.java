package defpackage;
public final class vk {
    public static final vk a;
    public static final vk b;
    public static final vk[] c;

    static {
        ?? r0 = new Enum("STARS", 0);
        a = r0;
        ?? r1 = new Enum("TON", 1);
        b = r1;
        c = new vk[]{r0, r1};
    }

    public static vk valueOf(String str) {
        return (vk) Enum.valueOf(vk.class, str);
    }

    public static vk[] values() {
        return (vk[]) c.clone();
    }
}
