package defpackage;
public final class u41 {
    public static final u41 H;
    public static final u41 I;
    public static final u41 J;
    public static final u41 K;
    public static final u41 L;
    public static final u41 M;
    public static final u41[] N;
    public static final u41 e;
    public static final u41 f;
    public static final u41 h;
    public static final u41 n;
    public static final u41 r;
    public static final u41 s;
    public static final u41 w;
    public static final u41 x;
    public static final u41 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final t41 d;

    static {
        t41 t41Var = t41.SAVED_TO_GALLERY;
        u41 u41Var = new u41("PHOTO", 0, "PhotoSavedHint", 2131746796, t41Var);
        e = u41Var;
        u41 u41Var2 = new u41("PHOTOS", 1, "PhotosSavedHint", t41Var);
        f = u41Var2;
        u41 u41Var3 = new u41("VIDEO", 2, "VideoSavedHint", 2131742996, t41Var);
        h = u41Var3;
        u41 u41Var4 = new u41("VIDEOS", 3, "VideosSavedHint", t41Var);
        n = u41Var4;
        u41 u41Var5 = new u41("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748470, t41Var);
        r = u41Var5;
        u41 u41Var6 = new u41("LIVEPHOTOS", 5, "LivePhotosSavedHint", t41Var);
        s = u41Var6;
        u41 u41Var7 = new u41("MEDIA", 6, "MediaSavedHint", t41Var);
        w = u41Var7;
        t41 t41Var2 = t41.SAVED_TO_DOWNLOADS;
        u41 u41Var8 = new u41("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746795, t41Var2);
        x = u41Var8;
        u41 u41Var9 = new u41("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131742995, t41Var2);
        y = u41Var9;
        u41 u41Var10 = new u41("GIF", 9, "GifSavedHint", 2131750350, t41.SAVED_TO_GIFS);
        H = u41Var10;
        u41 u41Var11 = new u41("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750349, t41Var2);
        I = u41Var11;
        t41 t41Var3 = t41.SAVED_TO_MUSIC;
        u41 u41Var12 = new u41("AUDIO", 11, "AudioSavedHint", 2131753862, t41Var3);
        J = u41Var12;
        u41 u41Var13 = new u41("AUDIOS", 12, "AudiosSavedHint", t41Var3);
        K = u41Var13;
        u41 u41Var14 = new u41("UNKNOWN", 13, "FileSavedHintLinked", 2131750751, t41Var2);
        L = u41Var14;
        u41 u41Var15 = new u41("UNKNOWNS", 14, "FilesSavedHintLinked", t41Var2);
        M = u41Var15;
        N = new u41[]{u41Var, u41Var2, u41Var3, u41Var4, u41Var5, u41Var6, u41Var7, u41Var8, u41Var9, u41Var10, u41Var11, u41Var12, u41Var13, u41Var14, u41Var15};
    }

    public u41(String str, int i, String str2, t41 t41Var) {
        this.a = str2;
        this.d = t41Var;
        this.b = 0;
        this.c = true;
    }

    public static u41 valueOf(String str) {
        return (u41) Enum.valueOf(u41.class, str);
    }

    public static u41[] values() {
        return (u41[]) N.clone();
    }

    public u41(String str, int i, String str2, int i2, t41 t41Var) {
        this.a = str2;
        this.b = i2;
        this.d = t41Var;
        this.c = false;
    }
}
