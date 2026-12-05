package defpackage;
public final class vk2 {
    public static final vk2 a;
    public static final vk2[] b;
    vk2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new vk2[]{r0, r1};
    }

    public static vk2 valueOf(String str) {
        return (vk2) Enum.valueOf(vk2.class, str);
    }

    public static vk2[] values() {
        return (vk2[]) b.clone();
    }
}
