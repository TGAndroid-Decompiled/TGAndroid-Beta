package defpackage;
public final class o31 {
    public static final o31 E;
    public static final o31 F;
    public static final o31 G;
    public static final o31 H;
    public static final o31 I;
    public static final o31 J;
    public static final o31[] K;
    public static final o31 e;
    public static final o31 f;
    public static final o31 h;
    public static final o31 n;
    public static final o31 r;
    public static final o31 s;
    public static final o31 w;
    public static final o31 x;
    public static final o31 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final n31 d;

    static {
        n31 n31Var = n31.SAVED_TO_GALLERY;
        o31 o31Var = new o31("PHOTO", 0, "PhotoSavedHint", 2131746978, n31Var);
        e = o31Var;
        o31 o31Var2 = new o31("PHOTOS", 1, "PhotosSavedHint", n31Var);
        f = o31Var2;
        o31 o31Var3 = new o31("VIDEO", 2, "VideoSavedHint", 2131743224, n31Var);
        h = o31Var3;
        o31 o31Var4 = new o31("VIDEOS", 3, "VideosSavedHint", n31Var);
        n = o31Var4;
        o31 o31Var5 = new o31("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748577, n31Var);
        r = o31Var5;
        o31 o31Var6 = new o31("LIVEPHOTOS", 5, "LivePhotosSavedHint", n31Var);
        s = o31Var6;
        o31 o31Var7 = new o31("MEDIA", 6, "MediaSavedHint", n31Var);
        w = o31Var7;
        n31 n31Var2 = n31.SAVED_TO_DOWNLOADS;
        o31 o31Var8 = new o31("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746977, n31Var2);
        x = o31Var8;
        o31 o31Var9 = new o31("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131743223, n31Var2);
        y = o31Var9;
        o31 o31Var10 = new o31("GIF", 9, "GifSavedHint", 2131750423, n31.SAVED_TO_GIFS);
        E = o31Var10;
        o31 o31Var11 = new o31("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750422, n31Var2);
        F = o31Var11;
        n31 n31Var3 = n31.SAVED_TO_MUSIC;
        o31 o31Var12 = new o31("AUDIO", 11, "AudioSavedHint", 2131753893, n31Var3);
        G = o31Var12;
        o31 o31Var13 = new o31("AUDIOS", 12, "AudiosSavedHint", n31Var3);
        H = o31Var13;
        o31 o31Var14 = new o31("UNKNOWN", 13, "FileSavedHintLinked", 2131750785, n31Var2);
        I = o31Var14;
        o31 o31Var15 = new o31("UNKNOWNS", 14, "FilesSavedHintLinked", n31Var2);
        J = o31Var15;
        K = new o31[]{o31Var, o31Var2, o31Var3, o31Var4, o31Var5, o31Var6, o31Var7, o31Var8, o31Var9, o31Var10, o31Var11, o31Var12, o31Var13, o31Var14, o31Var15};
    }

    public o31(String str, int i, String str2, n31 n31Var) {
        this.a = str2;
        this.d = n31Var;
        this.b = 0;
        this.c = true;
    }

    public static o31 valueOf(String str) {
        return (o31) Enum.valueOf(o31.class, str);
    }

    public static o31[] values() {
        return (o31[]) K.clone();
    }

    public o31(String str, int i, String str2, int i2, n31 n31Var) {
        this.a = str2;
        this.b = i2;
        this.d = n31Var;
        this.c = false;
    }
}
