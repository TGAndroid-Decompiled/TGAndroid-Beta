package defpackage;
public final class r02 {
    public static final r02 d;
    public static final r02 e;
    public static final r02[] f;
    public final q02 a;
    public final q02 b;
    public final int c;

    static {
        q02 q02Var = q02.a;
        q02 q02Var2 = q02.b;
        r02 r02Var = new r02("VOICE_TO_VIDEO", 0, q02Var, q02Var2, 2131624329);
        d = r02Var;
        q02 q02Var3 = q02.c;
        q02 q02Var4 = q02.d;
        r02 r02Var2 = new r02("STICKER_TO_KEYBOARD", 1, q02Var3, q02Var4, 2131624227);
        q02 q02Var5 = q02.e;
        r02 r02Var3 = new r02("SMILE_TO_KEYBOARD", 2, q02Var5, q02Var4, 2131624194);
        r02 r02Var4 = new r02("VIDEO_TO_VOICE", 3, q02Var2, q02Var, 2131624329);
        e = r02Var4;
        r02 r02Var5 = new r02("KEYBOARD_TO_STICKER", 4, q02Var4, q02Var3, 2131624077);
        q02 q02Var6 = q02.f;
        f = new r02[]{r02Var, r02Var2, r02Var3, r02Var4, r02Var5, new r02("KEYBOARD_TO_GIF", 5, q02Var4, q02Var6, 2131624075), new r02("KEYBOARD_TO_SMILE", 6, q02Var4, q02Var5, 2131624076), new r02("GIF_TO_KEYBOARD", 7, q02Var6, q02Var4, 2131624032), new r02("GIF_TO_SMILE", 8, q02Var6, q02Var5, 2131624033), new r02("SMILE_TO_GIF", 9, q02Var5, q02Var6, 2131624193), new r02("SMILE_TO_STICKER", 10, q02Var5, q02Var3, 2131624195), new r02("STICKER_TO_SMILE", 11, q02Var3, q02Var5, 2131624228)};
    }

    public r02(String str, int i, q02 q02Var, q02 q02Var2, int i2) {
        this.a = q02Var;
        this.b = q02Var2;
        this.c = i2;
    }

    public static r02 valueOf(String str) {
        return (r02) Enum.valueOf(r02.class, str);
    }

    public static r02[] values() {
        return (r02[]) f.clone();
    }
}
