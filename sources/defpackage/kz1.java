package defpackage;
public final class kz1 {
    public static final kz1 d;
    public static final kz1 e;
    public static final kz1[] f;
    public final jz1 a;
    public final jz1 b;
    public final int c;

    static {
        jz1 jz1Var = jz1.a;
        jz1 jz1Var2 = jz1.b;
        kz1 kz1Var = new kz1("VOICE_TO_VIDEO", 0, jz1Var, jz1Var2, 2131624328);
        d = kz1Var;
        jz1 jz1Var3 = jz1.c;
        jz1 jz1Var4 = jz1.d;
        kz1 kz1Var2 = new kz1("STICKER_TO_KEYBOARD", 1, jz1Var3, jz1Var4, 2131624226);
        jz1 jz1Var5 = jz1.e;
        kz1 kz1Var3 = new kz1("SMILE_TO_KEYBOARD", 2, jz1Var5, jz1Var4, 2131624193);
        kz1 kz1Var4 = new kz1("VIDEO_TO_VOICE", 3, jz1Var2, jz1Var, 2131624328);
        e = kz1Var4;
        kz1 kz1Var5 = new kz1("KEYBOARD_TO_STICKER", 4, jz1Var4, jz1Var3, 2131624076);
        jz1 jz1Var6 = jz1.f;
        f = new kz1[]{kz1Var, kz1Var2, kz1Var3, kz1Var4, kz1Var5, new kz1("KEYBOARD_TO_GIF", 5, jz1Var4, jz1Var6, 2131624074), new kz1("KEYBOARD_TO_SMILE", 6, jz1Var4, jz1Var5, 2131624075), new kz1("GIF_TO_KEYBOARD", 7, jz1Var6, jz1Var4, 2131624032), new kz1("GIF_TO_SMILE", 8, jz1Var6, jz1Var5, 2131624033), new kz1("SMILE_TO_GIF", 9, jz1Var5, jz1Var6, 2131624192), new kz1("SMILE_TO_STICKER", 10, jz1Var5, jz1Var3, 2131624194), new kz1("STICKER_TO_SMILE", 11, jz1Var3, jz1Var5, 2131624227)};
    }

    public kz1(String str, int i, jz1 jz1Var, jz1 jz1Var2, int i2) {
        this.a = jz1Var;
        this.b = jz1Var2;
        this.c = i2;
    }

    public static kz1 valueOf(String str) {
        return (kz1) Enum.valueOf(kz1.class, str);
    }

    public static kz1[] values() {
        return (kz1[]) f.clone();
    }
}
