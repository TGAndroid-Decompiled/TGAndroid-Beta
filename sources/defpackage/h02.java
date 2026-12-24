package defpackage;
public final class h02 {
    public static final h02 d;
    public static final h02 e;
    public static final h02[] f;
    public final g02 a;
    public final g02 b;
    public final int c;

    static {
        g02 g02Var = g02.a;
        g02 g02Var2 = g02.b;
        h02 h02Var = new h02("VOICE_TO_VIDEO", 0, g02Var, g02Var2, 2131624330);
        d = h02Var;
        g02 g02Var3 = g02.c;
        g02 g02Var4 = g02.d;
        h02 h02Var2 = new h02("STICKER_TO_KEYBOARD", 1, g02Var3, g02Var4, 2131624228);
        g02 g02Var5 = g02.e;
        h02 h02Var3 = new h02("SMILE_TO_KEYBOARD", 2, g02Var5, g02Var4, 2131624195);
        h02 h02Var4 = new h02("VIDEO_TO_VOICE", 3, g02Var2, g02Var, 2131624330);
        e = h02Var4;
        h02 h02Var5 = new h02("KEYBOARD_TO_STICKER", 4, g02Var4, g02Var3, 2131624078);
        g02 g02Var6 = g02.f;
        f = new h02[]{h02Var, h02Var2, h02Var3, h02Var4, h02Var5, new h02("KEYBOARD_TO_GIF", 5, g02Var4, g02Var6, 2131624076), new h02("KEYBOARD_TO_SMILE", 6, g02Var4, g02Var5, 2131624077), new h02("GIF_TO_KEYBOARD", 7, g02Var6, g02Var4, 2131624032), new h02("GIF_TO_SMILE", 8, g02Var6, g02Var5, 2131624033), new h02("SMILE_TO_GIF", 9, g02Var5, g02Var6, 2131624194), new h02("SMILE_TO_STICKER", 10, g02Var5, g02Var3, 2131624196), new h02("STICKER_TO_SMILE", 11, g02Var3, g02Var5, 2131624229)};
    }

    public h02(String str, int i, g02 g02Var, g02 g02Var2, int i2) {
        this.a = g02Var;
        this.b = g02Var2;
        this.c = i2;
    }

    public static h02 valueOf(String str) {
        return (h02) Enum.valueOf(h02.class, str);
    }

    public static h02[] values() {
        return (h02[]) f.clone();
    }
}
