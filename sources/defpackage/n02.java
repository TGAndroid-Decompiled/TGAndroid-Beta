package defpackage;
public final class n02 {
    public static final n02 d;
    public static final n02 e;
    public static final n02[] f;
    public final m02 a;
    public final m02 b;
    public final int c;

    static {
        m02 m02Var = m02.a;
        m02 m02Var2 = m02.b;
        n02 n02Var = new n02("VOICE_TO_VIDEO", 0, m02Var, m02Var2, 2131624329);
        d = n02Var;
        m02 m02Var3 = m02.c;
        m02 m02Var4 = m02.d;
        n02 n02Var2 = new n02("STICKER_TO_KEYBOARD", 1, m02Var3, m02Var4, 2131624227);
        m02 m02Var5 = m02.e;
        n02 n02Var3 = new n02("SMILE_TO_KEYBOARD", 2, m02Var5, m02Var4, 2131624194);
        n02 n02Var4 = new n02("VIDEO_TO_VOICE", 3, m02Var2, m02Var, 2131624329);
        e = n02Var4;
        n02 n02Var5 = new n02("KEYBOARD_TO_STICKER", 4, m02Var4, m02Var3, 2131624077);
        m02 m02Var6 = m02.f;
        f = new n02[]{n02Var, n02Var2, n02Var3, n02Var4, n02Var5, new n02("KEYBOARD_TO_GIF", 5, m02Var4, m02Var6, 2131624075), new n02("KEYBOARD_TO_SMILE", 6, m02Var4, m02Var5, 2131624076), new n02("GIF_TO_KEYBOARD", 7, m02Var6, m02Var4, 2131624032), new n02("GIF_TO_SMILE", 8, m02Var6, m02Var5, 2131624033), new n02("SMILE_TO_GIF", 9, m02Var5, m02Var6, 2131624193), new n02("SMILE_TO_STICKER", 10, m02Var5, m02Var3, 2131624195), new n02("STICKER_TO_SMILE", 11, m02Var3, m02Var5, 2131624228)};
    }

    public n02(String str, int i, m02 m02Var, m02 m02Var2, int i2) {
        this.a = m02Var;
        this.b = m02Var2;
        this.c = i2;
    }

    public static n02 valueOf(String str) {
        return (n02) Enum.valueOf(n02.class, str);
    }

    public static n02[] values() {
        return (n02[]) f.clone();
    }
}
