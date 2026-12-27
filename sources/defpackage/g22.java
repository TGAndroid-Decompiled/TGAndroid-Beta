package defpackage;
public final class g22 {
    public static final g22 d;
    public static final g22 e;
    public static final g22[] f;
    public final f22 a;
    public final f22 b;
    public final int c;

    static {
        f22 f22Var = f22.a;
        f22 f22Var2 = f22.b;
        g22 g22Var = new g22("VOICE_TO_VIDEO", 0, f22Var, f22Var2, 2131624346);
        d = g22Var;
        f22 f22Var3 = f22.c;
        f22 f22Var4 = f22.d;
        g22 g22Var2 = new g22("STICKER_TO_KEYBOARD", 1, f22Var3, f22Var4, 2131624241);
        f22 f22Var5 = f22.e;
        g22 g22Var3 = new g22("SMILE_TO_KEYBOARD", 2, f22Var5, f22Var4, 2131624208);
        g22 g22Var4 = new g22("VIDEO_TO_VOICE", 3, f22Var2, f22Var, 2131624346);
        e = g22Var4;
        g22 g22Var5 = new g22("KEYBOARD_TO_STICKER", 4, f22Var4, f22Var3, 2131624094);
        f22 f22Var6 = f22.f;
        f = new g22[]{g22Var, g22Var2, g22Var3, g22Var4, g22Var5, new g22("KEYBOARD_TO_GIF", 5, f22Var4, f22Var6, 2131624092), new g22("KEYBOARD_TO_SMILE", 6, f22Var4, f22Var5, 2131624093), new g22("GIF_TO_KEYBOARD", 7, f22Var6, f22Var4, 2131624046), new g22("GIF_TO_SMILE", 8, f22Var6, f22Var5, 2131624047), new g22("SMILE_TO_GIF", 9, f22Var5, f22Var6, 2131624207), new g22("SMILE_TO_STICKER", 10, f22Var5, f22Var3, 2131624209), new g22("STICKER_TO_SMILE", 11, f22Var3, f22Var5, 2131624242)};
    }

    public g22(String str, int i, f22 f22Var, f22 f22Var2, int i2) {
        this.a = f22Var;
        this.b = f22Var2;
        this.c = i2;
    }

    public static g22 valueOf(String str) {
        return (g22) Enum.valueOf(g22.class, str);
    }

    public static g22[] values() {
        return (g22[]) f.clone();
    }
}
