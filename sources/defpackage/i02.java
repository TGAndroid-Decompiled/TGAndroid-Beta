package defpackage;
public final class i02 {
    public static final i02 d;
    public static final i02 e;
    public static final i02[] f;
    public final h02 a;
    public final h02 b;
    public final int c;

    static {
        h02 h02Var = h02.a;
        h02 h02Var2 = h02.b;
        i02 i02Var = new i02("VOICE_TO_VIDEO", 0, h02Var, h02Var2, 2131624328);
        d = i02Var;
        h02 h02Var3 = h02.c;
        h02 h02Var4 = h02.d;
        i02 i02Var2 = new i02("STICKER_TO_KEYBOARD", 1, h02Var3, h02Var4, 2131624226);
        h02 h02Var5 = h02.e;
        i02 i02Var3 = new i02("SMILE_TO_KEYBOARD", 2, h02Var5, h02Var4, 2131624193);
        i02 i02Var4 = new i02("VIDEO_TO_VOICE", 3, h02Var2, h02Var, 2131624328);
        e = i02Var4;
        i02 i02Var5 = new i02("KEYBOARD_TO_STICKER", 4, h02Var4, h02Var3, 2131624076);
        h02 h02Var6 = h02.f;
        f = new i02[]{i02Var, i02Var2, i02Var3, i02Var4, i02Var5, new i02("KEYBOARD_TO_GIF", 5, h02Var4, h02Var6, 2131624074), new i02("KEYBOARD_TO_SMILE", 6, h02Var4, h02Var5, 2131624075), new i02("GIF_TO_KEYBOARD", 7, h02Var6, h02Var4, 2131624032), new i02("GIF_TO_SMILE", 8, h02Var6, h02Var5, 2131624033), new i02("SMILE_TO_GIF", 9, h02Var5, h02Var6, 2131624192), new i02("SMILE_TO_STICKER", 10, h02Var5, h02Var3, 2131624194), new i02("STICKER_TO_SMILE", 11, h02Var3, h02Var5, 2131624227)};
    }

    public i02(String str, int i, h02 h02Var, h02 h02Var2, int i2) {
        this.a = h02Var;
        this.b = h02Var2;
        this.c = i2;
    }

    public static i02 valueOf(String str) {
        return (i02) Enum.valueOf(i02.class, str);
    }

    public static i02[] values() {
        return (i02[]) f.clone();
    }
}
