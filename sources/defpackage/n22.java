package defpackage;
public final class n22 {
    public static final n22 d;
    public static final n22 e;
    public static final n22[] f;
    public final m22 a;
    public final m22 b;
    public final int c;

    static {
        m22 m22Var = m22.a;
        m22 m22Var2 = m22.b;
        n22 n22Var = new n22("VOICE_TO_VIDEO", 0, m22Var, m22Var2, 2131624346);
        d = n22Var;
        m22 m22Var3 = m22.c;
        m22 m22Var4 = m22.d;
        n22 n22Var2 = new n22("STICKER_TO_KEYBOARD", 1, m22Var3, m22Var4, 2131624241);
        m22 m22Var5 = m22.e;
        n22 n22Var3 = new n22("SMILE_TO_KEYBOARD", 2, m22Var5, m22Var4, 2131624208);
        n22 n22Var4 = new n22("VIDEO_TO_VOICE", 3, m22Var2, m22Var, 2131624346);
        e = n22Var4;
        n22 n22Var5 = new n22("KEYBOARD_TO_STICKER", 4, m22Var4, m22Var3, 2131624094);
        m22 m22Var6 = m22.f;
        f = new n22[]{n22Var, n22Var2, n22Var3, n22Var4, n22Var5, new n22("KEYBOARD_TO_GIF", 5, m22Var4, m22Var6, 2131624092), new n22("KEYBOARD_TO_SMILE", 6, m22Var4, m22Var5, 2131624093), new n22("GIF_TO_KEYBOARD", 7, m22Var6, m22Var4, 2131624046), new n22("GIF_TO_SMILE", 8, m22Var6, m22Var5, 2131624047), new n22("SMILE_TO_GIF", 9, m22Var5, m22Var6, 2131624207), new n22("SMILE_TO_STICKER", 10, m22Var5, m22Var3, 2131624209), new n22("STICKER_TO_SMILE", 11, m22Var3, m22Var5, 2131624242)};
    }

    public n22(String str, int i, m22 m22Var, m22 m22Var2, int i2) {
        this.a = m22Var;
        this.b = m22Var2;
        this.c = i2;
    }

    public static n22 valueOf(String str) {
        return (n22) Enum.valueOf(n22.class, str);
    }

    public static n22[] values() {
        return (n22[]) f.clone();
    }
}
