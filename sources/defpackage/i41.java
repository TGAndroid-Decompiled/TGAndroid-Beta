package defpackage;
public final class i41 {
    public static final i41 H;
    public static final i41 I;
    public static final i41 J;
    public static final i41 K;
    public static final i41 L;
    public static final i41 M;
    public static final i41[] N;
    public static final i41 e;
    public static final i41 f;
    public static final i41 h;
    public static final i41 n;
    public static final i41 r;
    public static final i41 s;
    public static final i41 w;
    public static final i41 x;
    public static final i41 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final h41 d;

    static {
        h41 h41Var = h41.SAVED_TO_GALLERY;
        i41 i41Var = new i41("PHOTO", 0, "PhotoSavedHint", 2131746796, h41Var);
        e = i41Var;
        i41 i41Var2 = new i41("PHOTOS", 1, "PhotosSavedHint", h41Var);
        f = i41Var2;
        i41 i41Var3 = new i41("VIDEO", 2, "VideoSavedHint", 2131742994, h41Var);
        h = i41Var3;
        i41 i41Var4 = new i41("VIDEOS", 3, "VideosSavedHint", h41Var);
        n = i41Var4;
        i41 i41Var5 = new i41("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748470, h41Var);
        r = i41Var5;
        i41 i41Var6 = new i41("LIVEPHOTOS", 5, "LivePhotosSavedHint", h41Var);
        s = i41Var6;
        i41 i41Var7 = new i41("MEDIA", 6, "MediaSavedHint", h41Var);
        w = i41Var7;
        h41 h41Var2 = h41.SAVED_TO_DOWNLOADS;
        i41 i41Var8 = new i41("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746795, h41Var2);
        x = i41Var8;
        i41 i41Var9 = new i41("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131742993, h41Var2);
        y = i41Var9;
        i41 i41Var10 = new i41("GIF", 9, "GifSavedHint", 2131750350, h41.SAVED_TO_GIFS);
        H = i41Var10;
        i41 i41Var11 = new i41("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750349, h41Var2);
        I = i41Var11;
        h41 h41Var3 = h41.SAVED_TO_MUSIC;
        i41 i41Var12 = new i41("AUDIO", 11, "AudioSavedHint", 2131753862, h41Var3);
        J = i41Var12;
        i41 i41Var13 = new i41("AUDIOS", 12, "AudiosSavedHint", h41Var3);
        K = i41Var13;
        i41 i41Var14 = new i41("UNKNOWN", 13, "FileSavedHintLinked", 2131750751, h41Var2);
        L = i41Var14;
        i41 i41Var15 = new i41("UNKNOWNS", 14, "FilesSavedHintLinked", h41Var2);
        M = i41Var15;
        N = new i41[]{i41Var, i41Var2, i41Var3, i41Var4, i41Var5, i41Var6, i41Var7, i41Var8, i41Var9, i41Var10, i41Var11, i41Var12, i41Var13, i41Var14, i41Var15};
    }

    public i41(String str, int i, String str2, h41 h41Var) {
        this.a = str2;
        this.d = h41Var;
        this.b = 0;
        this.c = true;
    }

    public static i41 valueOf(String str) {
        return (i41) Enum.valueOf(i41.class, str);
    }

    public static i41[] values() {
        return (i41[]) N.clone();
    }

    public i41(String str, int i, String str2, int i2, h41 h41Var) {
        this.a = str2;
        this.b = i2;
        this.d = h41Var;
        this.c = false;
    }
}
