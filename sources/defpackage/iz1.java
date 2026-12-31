package defpackage;
public final class iz1 {
    public static final iz1 d;
    public static final iz1 e;
    public static final iz1[] f;
    public final hz1 a;
    public final hz1 b;
    public final int c;

    static {
        hz1 hz1Var = hz1.a;
        hz1 hz1Var2 = hz1.b;
        iz1 iz1Var = new iz1("VOICE_TO_VIDEO", 0, hz1Var, hz1Var2, 2131624346);
        d = iz1Var;
        hz1 hz1Var3 = hz1.c;
        hz1 hz1Var4 = hz1.d;
        iz1 iz1Var2 = new iz1("STICKER_TO_KEYBOARD", 1, hz1Var3, hz1Var4, 2131624241);
        hz1 hz1Var5 = hz1.e;
        iz1 iz1Var3 = new iz1("SMILE_TO_KEYBOARD", 2, hz1Var5, hz1Var4, 2131624208);
        iz1 iz1Var4 = new iz1("VIDEO_TO_VOICE", 3, hz1Var2, hz1Var, 2131624346);
        e = iz1Var4;
        iz1 iz1Var5 = new iz1("KEYBOARD_TO_STICKER", 4, hz1Var4, hz1Var3, 2131624094);
        hz1 hz1Var6 = hz1.f;
        f = new iz1[]{iz1Var, iz1Var2, iz1Var3, iz1Var4, iz1Var5, new iz1("KEYBOARD_TO_GIF", 5, hz1Var4, hz1Var6, 2131624092), new iz1("KEYBOARD_TO_SMILE", 6, hz1Var4, hz1Var5, 2131624093), new iz1("GIF_TO_KEYBOARD", 7, hz1Var6, hz1Var4, 2131624046), new iz1("GIF_TO_SMILE", 8, hz1Var6, hz1Var5, 2131624047), new iz1("SMILE_TO_GIF", 9, hz1Var5, hz1Var6, 2131624207), new iz1("SMILE_TO_STICKER", 10, hz1Var5, hz1Var3, 2131624209), new iz1("STICKER_TO_SMILE", 11, hz1Var3, hz1Var5, 2131624242)};
    }

    public iz1(String str, int i, hz1 hz1Var, hz1 hz1Var2, int i2) {
        this.a = hz1Var;
        this.b = hz1Var2;
        this.c = i2;
    }

    public static iz1 valueOf(String str) {
        return (iz1) Enum.valueOf(iz1.class, str);
    }

    public static iz1[] values() {
        return (iz1[]) f.clone();
    }
}
