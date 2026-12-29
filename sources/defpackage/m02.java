package defpackage;
public final class m02 {
    public static final m02 d;
    public static final m02 e;
    public static final m02[] f;
    public final l02 a;
    public final l02 b;
    public final int c;

    static {
        l02 l02Var = l02.a;
        l02 l02Var2 = l02.b;
        m02 m02Var = new m02("VOICE_TO_VIDEO", 0, l02Var, l02Var2, 2131624346);
        d = m02Var;
        l02 l02Var3 = l02.c;
        l02 l02Var4 = l02.d;
        m02 m02Var2 = new m02("STICKER_TO_KEYBOARD", 1, l02Var3, l02Var4, 2131624241);
        l02 l02Var5 = l02.e;
        m02 m02Var3 = new m02("SMILE_TO_KEYBOARD", 2, l02Var5, l02Var4, 2131624208);
        m02 m02Var4 = new m02("VIDEO_TO_VOICE", 3, l02Var2, l02Var, 2131624346);
        e = m02Var4;
        m02 m02Var5 = new m02("KEYBOARD_TO_STICKER", 4, l02Var4, l02Var3, 2131624094);
        l02 l02Var6 = l02.f;
        f = new m02[]{m02Var, m02Var2, m02Var3, m02Var4, m02Var5, new m02("KEYBOARD_TO_GIF", 5, l02Var4, l02Var6, 2131624092), new m02("KEYBOARD_TO_SMILE", 6, l02Var4, l02Var5, 2131624093), new m02("GIF_TO_KEYBOARD", 7, l02Var6, l02Var4, 2131624046), new m02("GIF_TO_SMILE", 8, l02Var6, l02Var5, 2131624047), new m02("SMILE_TO_GIF", 9, l02Var5, l02Var6, 2131624207), new m02("SMILE_TO_STICKER", 10, l02Var5, l02Var3, 2131624209), new m02("STICKER_TO_SMILE", 11, l02Var3, l02Var5, 2131624242)};
    }

    public m02(String str, int i, l02 l02Var, l02 l02Var2, int i2) {
        this.a = l02Var;
        this.b = l02Var2;
        this.c = i2;
    }

    public static m02 valueOf(String str) {
        return (m02) Enum.valueOf(m02.class, str);
    }

    public static m02[] values() {
        return (m02[]) f.clone();
    }
}
