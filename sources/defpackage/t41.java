package defpackage;
public final class t41 {
    public static final t41 H;
    public static final t41 I;
    public static final t41 J;
    public static final t41 K;
    public static final t41 L;
    public static final t41 M;
    public static final t41[] N;
    public static final t41 e;
    public static final t41 f;
    public static final t41 h;
    public static final t41 n;
    public static final t41 r;
    public static final t41 s;
    public static final t41 w;
    public static final t41 x;
    public static final t41 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final s41 d;

    static {
        s41 s41Var = s41.SAVED_TO_GALLERY;
        t41 t41Var = new t41("PHOTO", 0, "PhotoSavedHint", 2131746829, s41Var);
        e = t41Var;
        t41 t41Var2 = new t41("PHOTOS", 1, "PhotosSavedHint", s41Var);
        f = t41Var2;
        t41 t41Var3 = new t41("VIDEO", 2, "VideoSavedHint", 2131743031, s41Var);
        h = t41Var3;
        t41 t41Var4 = new t41("VIDEOS", 3, "VideosSavedHint", s41Var);
        n = t41Var4;
        t41 t41Var5 = new t41("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748473, s41Var);
        r = t41Var5;
        t41 t41Var6 = new t41("LIVEPHOTOS", 5, "LivePhotosSavedHint", s41Var);
        s = t41Var6;
        t41 t41Var7 = new t41("MEDIA", 6, "MediaSavedHint", s41Var);
        w = t41Var7;
        s41 s41Var2 = s41.SAVED_TO_DOWNLOADS;
        t41 t41Var8 = new t41("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746828, s41Var2);
        x = t41Var8;
        t41 t41Var9 = new t41("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131743030, s41Var2);
        y = t41Var9;
        t41 t41Var10 = new t41("GIF", 9, "GifSavedHint", 2131750350, s41.SAVED_TO_GIFS);
        H = t41Var10;
        t41 t41Var11 = new t41("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750349, s41Var2);
        I = t41Var11;
        s41 s41Var3 = s41.SAVED_TO_MUSIC;
        t41 t41Var12 = new t41("AUDIO", 11, "AudioSavedHint", 2131753862, s41Var3);
        J = t41Var12;
        t41 t41Var13 = new t41("AUDIOS", 12, "AudiosSavedHint", s41Var3);
        K = t41Var13;
        t41 t41Var14 = new t41("UNKNOWN", 13, "FileSavedHintLinked", 2131750751, s41Var2);
        L = t41Var14;
        t41 t41Var15 = new t41("UNKNOWNS", 14, "FilesSavedHintLinked", s41Var2);
        M = t41Var15;
        N = new t41[]{t41Var, t41Var2, t41Var3, t41Var4, t41Var5, t41Var6, t41Var7, t41Var8, t41Var9, t41Var10, t41Var11, t41Var12, t41Var13, t41Var14, t41Var15};
    }

    public t41(String str, int i, String str2, s41 s41Var) {
        this.a = str2;
        this.d = s41Var;
        this.b = 0;
        this.c = true;
    }

    public static t41 valueOf(String str) {
        return (t41) Enum.valueOf(t41.class, str);
    }

    public static t41[] values() {
        return (t41[]) N.clone();
    }

    public t41(String str, int i, String str2, int i2, s41 s41Var) {
        this.a = str2;
        this.b = i2;
        this.d = s41Var;
        this.c = false;
    }
}
