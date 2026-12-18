package defpackage;
public final class q12 {
    public static final q12 d;
    public static final q12 e;
    public static final q12[] f;
    public final p12 a;
    public final p12 b;
    public final int c;

    static {
        p12 p12Var = p12.a;
        p12 p12Var2 = p12.b;
        q12 q12Var = new q12("VOICE_TO_VIDEO", 0, p12Var, p12Var2, 2131624345);
        d = q12Var;
        p12 p12Var3 = p12.c;
        p12 p12Var4 = p12.d;
        q12 q12Var2 = new q12("STICKER_TO_KEYBOARD", 1, p12Var3, p12Var4, 2131624240);
        p12 p12Var5 = p12.e;
        q12 q12Var3 = new q12("SMILE_TO_KEYBOARD", 2, p12Var5, p12Var4, 2131624207);
        q12 q12Var4 = new q12("VIDEO_TO_VOICE", 3, p12Var2, p12Var, 2131624345);
        e = q12Var4;
        q12 q12Var5 = new q12("KEYBOARD_TO_STICKER", 4, p12Var4, p12Var3, 2131624093);
        p12 p12Var6 = p12.f;
        f = new q12[]{q12Var, q12Var2, q12Var3, q12Var4, q12Var5, new q12("KEYBOARD_TO_GIF", 5, p12Var4, p12Var6, 2131624091), new q12("KEYBOARD_TO_SMILE", 6, p12Var4, p12Var5, 2131624092), new q12("GIF_TO_KEYBOARD", 7, p12Var6, p12Var4, 2131624046), new q12("GIF_TO_SMILE", 8, p12Var6, p12Var5, 2131624047), new q12("SMILE_TO_GIF", 9, p12Var5, p12Var6, 2131624206), new q12("SMILE_TO_STICKER", 10, p12Var5, p12Var3, 2131624208), new q12("STICKER_TO_SMILE", 11, p12Var3, p12Var5, 2131624241)};
    }

    public q12(String str, int i, p12 p12Var, p12 p12Var2, int i2) {
        this.a = p12Var;
        this.b = p12Var2;
        this.c = i2;
    }

    public static q12 valueOf(String str) {
        return (q12) Enum.valueOf(q12.class, str);
    }

    public static q12[] values() {
        return (q12[]) f.clone();
    }
}
