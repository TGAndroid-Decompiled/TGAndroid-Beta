package defpackage;
public final class l02 {
    public static final l02 d;
    public static final l02 e;
    public static final l02[] f;
    public final k02 a;
    public final k02 b;
    public final int c;

    static {
        k02 k02Var = k02.a;
        k02 k02Var2 = k02.b;
        l02 l02Var = new l02("VOICE_TO_VIDEO", 0, k02Var, k02Var2, 2131624346);
        d = l02Var;
        k02 k02Var3 = k02.c;
        k02 k02Var4 = k02.d;
        l02 l02Var2 = new l02("STICKER_TO_KEYBOARD", 1, k02Var3, k02Var4, 2131624241);
        k02 k02Var5 = k02.e;
        l02 l02Var3 = new l02("SMILE_TO_KEYBOARD", 2, k02Var5, k02Var4, 2131624208);
        l02 l02Var4 = new l02("VIDEO_TO_VOICE", 3, k02Var2, k02Var, 2131624346);
        e = l02Var4;
        l02 l02Var5 = new l02("KEYBOARD_TO_STICKER", 4, k02Var4, k02Var3, 2131624094);
        k02 k02Var6 = k02.f;
        f = new l02[]{l02Var, l02Var2, l02Var3, l02Var4, l02Var5, new l02("KEYBOARD_TO_GIF", 5, k02Var4, k02Var6, 2131624092), new l02("KEYBOARD_TO_SMILE", 6, k02Var4, k02Var5, 2131624093), new l02("GIF_TO_KEYBOARD", 7, k02Var6, k02Var4, 2131624046), new l02("GIF_TO_SMILE", 8, k02Var6, k02Var5, 2131624047), new l02("SMILE_TO_GIF", 9, k02Var5, k02Var6, 2131624207), new l02("SMILE_TO_STICKER", 10, k02Var5, k02Var3, 2131624209), new l02("STICKER_TO_SMILE", 11, k02Var3, k02Var5, 2131624242)};
    }

    public l02(String str, int i, k02 k02Var, k02 k02Var2, int i2) {
        this.a = k02Var;
        this.b = k02Var2;
        this.c = i2;
    }

    public static l02 valueOf(String str) {
        return (l02) Enum.valueOf(l02.class, str);
    }

    public static l02[] values() {
        return (l02[]) f.clone();
    }
}
