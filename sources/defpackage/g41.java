package defpackage;
public final class g41 {
    public static final g41 E;
    public static final g41 F;
    public static final g41 G;
    public static final g41 H;
    public static final g41 I;
    public static final g41 J;
    public static final g41[] K;
    public static final g41 e;
    public static final g41 f;
    public static final g41 h;
    public static final g41 n;
    public static final g41 r;
    public static final g41 s;
    public static final g41 w;
    public static final g41 x;
    public static final g41 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final f41 d;

    static {
        f41 f41Var = f41.SAVED_TO_GALLERY;
        g41 g41Var = new g41("PHOTO", 0, "PhotoSavedHint", 2131746939, f41Var);
        e = g41Var;
        g41 g41Var2 = new g41("PHOTOS", 1, "PhotosSavedHint", f41Var);
        f = g41Var2;
        g41 g41Var3 = new g41("VIDEO", 2, "VideoSavedHint", 2131743179, f41Var);
        h = g41Var3;
        g41 g41Var4 = new g41("VIDEOS", 3, "VideosSavedHint", f41Var);
        n = g41Var4;
        g41 g41Var5 = new g41("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748578, f41Var);
        r = g41Var5;
        g41 g41Var6 = new g41("LIVEPHOTOS", 5, "LivePhotosSavedHint", f41Var);
        s = g41Var6;
        g41 g41Var7 = new g41("MEDIA", 6, "MediaSavedHint", f41Var);
        w = g41Var7;
        f41 f41Var2 = f41.SAVED_TO_DOWNLOADS;
        g41 g41Var8 = new g41("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746938, f41Var2);
        x = g41Var8;
        g41 g41Var9 = new g41("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131743178, f41Var2);
        y = g41Var9;
        g41 g41Var10 = new g41("GIF", 9, "GifSavedHint", 2131750424, f41.SAVED_TO_GIFS);
        E = g41Var10;
        g41 g41Var11 = new g41("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750423, f41Var2);
        F = g41Var11;
        f41 f41Var3 = f41.SAVED_TO_MUSIC;
        g41 g41Var12 = new g41("AUDIO", 11, "AudioSavedHint", 2131753893, f41Var3);
        G = g41Var12;
        g41 g41Var13 = new g41("AUDIOS", 12, "AudiosSavedHint", f41Var3);
        H = g41Var13;
        g41 g41Var14 = new g41("UNKNOWN", 13, "FileSavedHintLinked", 2131750786, f41Var2);
        I = g41Var14;
        g41 g41Var15 = new g41("UNKNOWNS", 14, "FilesSavedHintLinked", f41Var2);
        J = g41Var15;
        K = new g41[]{g41Var, g41Var2, g41Var3, g41Var4, g41Var5, g41Var6, g41Var7, g41Var8, g41Var9, g41Var10, g41Var11, g41Var12, g41Var13, g41Var14, g41Var15};
    }

    public g41(String str, int i, String str2, f41 f41Var) {
        this.a = str2;
        this.d = f41Var;
        this.b = 0;
        this.c = true;
    }

    public static g41 valueOf(String str) {
        return (g41) Enum.valueOf(g41.class, str);
    }

    public static g41[] values() {
        return (g41[]) K.clone();
    }

    public g41(String str, int i, String str2, int i2, f41 f41Var) {
        this.a = str2;
        this.b = i2;
        this.d = f41Var;
        this.c = false;
    }
}
