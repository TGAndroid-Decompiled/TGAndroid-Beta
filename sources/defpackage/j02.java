package defpackage;
public final class j02 {
    public static final j02 d;
    public static final j02 e;
    public static final j02[] f;
    public final i02 a;
    public final i02 b;
    public final int c;

    static {
        i02 i02Var = i02.a;
        i02 i02Var2 = i02.b;
        j02 j02Var = new j02("VOICE_TO_VIDEO", 0, i02Var, i02Var2, 2131624328);
        d = j02Var;
        i02 i02Var3 = i02.c;
        i02 i02Var4 = i02.d;
        j02 j02Var2 = new j02("STICKER_TO_KEYBOARD", 1, i02Var3, i02Var4, 2131624226);
        i02 i02Var5 = i02.e;
        j02 j02Var3 = new j02("SMILE_TO_KEYBOARD", 2, i02Var5, i02Var4, 2131624193);
        j02 j02Var4 = new j02("VIDEO_TO_VOICE", 3, i02Var2, i02Var, 2131624328);
        e = j02Var4;
        j02 j02Var5 = new j02("KEYBOARD_TO_STICKER", 4, i02Var4, i02Var3, 2131624076);
        i02 i02Var6 = i02.f;
        f = new j02[]{j02Var, j02Var2, j02Var3, j02Var4, j02Var5, new j02("KEYBOARD_TO_GIF", 5, i02Var4, i02Var6, 2131624074), new j02("KEYBOARD_TO_SMILE", 6, i02Var4, i02Var5, 2131624075), new j02("GIF_TO_KEYBOARD", 7, i02Var6, i02Var4, 2131624032), new j02("GIF_TO_SMILE", 8, i02Var6, i02Var5, 2131624033), new j02("SMILE_TO_GIF", 9, i02Var5, i02Var6, 2131624192), new j02("SMILE_TO_STICKER", 10, i02Var5, i02Var3, 2131624194), new j02("STICKER_TO_SMILE", 11, i02Var3, i02Var5, 2131624227)};
    }

    public j02(String str, int i, i02 i02Var, i02 i02Var2, int i2) {
        this.a = i02Var;
        this.b = i02Var2;
        this.c = i2;
    }

    public static j02 valueOf(String str) {
        return (j02) Enum.valueOf(j02.class, str);
    }

    public static j02[] values() {
        return (j02[]) f.clone();
    }
}
