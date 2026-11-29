package defpackage;
public final class g02 {
    public static final g02 d;
    public static final g02 e;
    public static final g02[] f;
    public final f02 a;
    public final f02 b;
    public final int c;

    static {
        f02 f02Var = f02.a;
        f02 f02Var2 = f02.b;
        g02 g02Var = new g02("VOICE_TO_VIDEO", 0, f02Var, f02Var2, 2131624326);
        d = g02Var;
        f02 f02Var3 = f02.c;
        f02 f02Var4 = f02.d;
        g02 g02Var2 = new g02("STICKER_TO_KEYBOARD", 1, f02Var3, f02Var4, 2131624224);
        f02 f02Var5 = f02.e;
        g02 g02Var3 = new g02("SMILE_TO_KEYBOARD", 2, f02Var5, f02Var4, 2131624191);
        g02 g02Var4 = new g02("VIDEO_TO_VOICE", 3, f02Var2, f02Var, 2131624326);
        e = g02Var4;
        g02 g02Var5 = new g02("KEYBOARD_TO_STICKER", 4, f02Var4, f02Var3, 2131624076);
        f02 f02Var6 = f02.f;
        f = new g02[]{g02Var, g02Var2, g02Var3, g02Var4, g02Var5, new g02("KEYBOARD_TO_GIF", 5, f02Var4, f02Var6, 2131624074), new g02("KEYBOARD_TO_SMILE", 6, f02Var4, f02Var5, 2131624075), new g02("GIF_TO_KEYBOARD", 7, f02Var6, f02Var4, 2131624032), new g02("GIF_TO_SMILE", 8, f02Var6, f02Var5, 2131624033), new g02("SMILE_TO_GIF", 9, f02Var5, f02Var6, 2131624190), new g02("SMILE_TO_STICKER", 10, f02Var5, f02Var3, 2131624192), new g02("STICKER_TO_SMILE", 11, f02Var3, f02Var5, 2131624225)};
    }

    public g02(String str, int i, f02 f02Var, f02 f02Var2, int i2) {
        this.a = f02Var;
        this.b = f02Var2;
        this.c = i2;
    }

    public static g02 valueOf(String str) {
        return (g02) Enum.valueOf(g02.class, str);
    }

    public static g02[] values() {
        return (g02[]) f.clone();
    }
}
