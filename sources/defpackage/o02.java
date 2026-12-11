package defpackage;
public final class o02 {
    public static final o02 d;
    public static final o02 e;
    public static final o02[] f;
    public final n02 a;
    public final n02 b;
    public final int c;

    static {
        n02 n02Var = n02.a;
        n02 n02Var2 = n02.b;
        o02 o02Var = new o02("VOICE_TO_VIDEO", 0, n02Var, n02Var2, 2131624329);
        d = o02Var;
        n02 n02Var3 = n02.c;
        n02 n02Var4 = n02.d;
        o02 o02Var2 = new o02("STICKER_TO_KEYBOARD", 1, n02Var3, n02Var4, 2131624227);
        n02 n02Var5 = n02.e;
        o02 o02Var3 = new o02("SMILE_TO_KEYBOARD", 2, n02Var5, n02Var4, 2131624194);
        o02 o02Var4 = new o02("VIDEO_TO_VOICE", 3, n02Var2, n02Var, 2131624329);
        e = o02Var4;
        o02 o02Var5 = new o02("KEYBOARD_TO_STICKER", 4, n02Var4, n02Var3, 2131624077);
        n02 n02Var6 = n02.f;
        f = new o02[]{o02Var, o02Var2, o02Var3, o02Var4, o02Var5, new o02("KEYBOARD_TO_GIF", 5, n02Var4, n02Var6, 2131624075), new o02("KEYBOARD_TO_SMILE", 6, n02Var4, n02Var5, 2131624076), new o02("GIF_TO_KEYBOARD", 7, n02Var6, n02Var4, 2131624032), new o02("GIF_TO_SMILE", 8, n02Var6, n02Var5, 2131624033), new o02("SMILE_TO_GIF", 9, n02Var5, n02Var6, 2131624193), new o02("SMILE_TO_STICKER", 10, n02Var5, n02Var3, 2131624195), new o02("STICKER_TO_SMILE", 11, n02Var3, n02Var5, 2131624228)};
    }

    public o02(String str, int i, n02 n02Var, n02 n02Var2, int i2) {
        this.a = n02Var;
        this.b = n02Var2;
        this.c = i2;
    }

    public static o02 valueOf(String str) {
        return (o02) Enum.valueOf(o02.class, str);
    }

    public static o02[] values() {
        return (o02[]) f.clone();
    }
}
