package defpackage;
public final class l22 {
    public static final l22 d;
    public static final l22 e;
    public static final l22[] f;
    public final k22 a;
    public final k22 b;
    public final int c;

    static {
        k22 k22Var = k22.a;
        k22 k22Var2 = k22.b;
        l22 l22Var = new l22("VOICE_TO_VIDEO", 0, k22Var, k22Var2, 2131624346);
        d = l22Var;
        k22 k22Var3 = k22.c;
        k22 k22Var4 = k22.d;
        l22 l22Var2 = new l22("STICKER_TO_KEYBOARD", 1, k22Var3, k22Var4, 2131624241);
        k22 k22Var5 = k22.e;
        l22 l22Var3 = new l22("SMILE_TO_KEYBOARD", 2, k22Var5, k22Var4, 2131624208);
        l22 l22Var4 = new l22("VIDEO_TO_VOICE", 3, k22Var2, k22Var, 2131624346);
        e = l22Var4;
        l22 l22Var5 = new l22("KEYBOARD_TO_STICKER", 4, k22Var4, k22Var3, 2131624094);
        k22 k22Var6 = k22.f;
        f = new l22[]{l22Var, l22Var2, l22Var3, l22Var4, l22Var5, new l22("KEYBOARD_TO_GIF", 5, k22Var4, k22Var6, 2131624092), new l22("KEYBOARD_TO_SMILE", 6, k22Var4, k22Var5, 2131624093), new l22("GIF_TO_KEYBOARD", 7, k22Var6, k22Var4, 2131624046), new l22("GIF_TO_SMILE", 8, k22Var6, k22Var5, 2131624047), new l22("SMILE_TO_GIF", 9, k22Var5, k22Var6, 2131624207), new l22("SMILE_TO_STICKER", 10, k22Var5, k22Var3, 2131624209), new l22("STICKER_TO_SMILE", 11, k22Var3, k22Var5, 2131624242)};
    }

    public l22(String str, int i, k22 k22Var, k22 k22Var2, int i2) {
        this.a = k22Var;
        this.b = k22Var2;
        this.c = i2;
    }

    public static l22 valueOf(String str) {
        return (l22) Enum.valueOf(l22.class, str);
    }

    public static l22[] values() {
        return (l22[]) f.clone();
    }
}
