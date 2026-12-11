package defpackage;
public final class l41 {
    public static final l41 E;
    public static final l41 F;
    public static final l41 G;
    public static final l41 H;
    public static final l41 I;
    public static final l41 J;
    public static final l41[] K;
    public static final l41 e;
    public static final l41 f;
    public static final l41 h;
    public static final l41 n;
    public static final l41 r;
    public static final l41 s;
    public static final l41 w;
    public static final l41 x;
    public static final l41 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final k41 d;

    static {
        k41 k41Var = k41.SAVED_TO_GALLERY;
        l41 l41Var = new l41("PHOTO", 0, "PhotoSavedHint", 2131746922, k41Var);
        e = l41Var;
        l41 l41Var2 = new l41("PHOTOS", 1, "PhotosSavedHint", k41Var);
        f = l41Var2;
        l41 l41Var3 = new l41("VIDEO", 2, "VideoSavedHint", 2131743156, k41Var);
        h = l41Var3;
        l41 l41Var4 = new l41("VIDEOS", 3, "VideosSavedHint", k41Var);
        n = l41Var4;
        l41 l41Var5 = new l41("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748561, k41Var);
        r = l41Var5;
        l41 l41Var6 = new l41("LIVEPHOTOS", 5, "LivePhotosSavedHint", k41Var);
        s = l41Var6;
        l41 l41Var7 = new l41("MEDIA", 6, "MediaSavedHint", k41Var);
        w = l41Var7;
        k41 k41Var2 = k41.SAVED_TO_DOWNLOADS;
        l41 l41Var8 = new l41("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746921, k41Var2);
        x = l41Var8;
        l41 l41Var9 = new l41("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131743155, k41Var2);
        y = l41Var9;
        l41 l41Var10 = new l41("GIF", 9, "GifSavedHint", 2131750425, k41.SAVED_TO_GIFS);
        E = l41Var10;
        l41 l41Var11 = new l41("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750424, k41Var2);
        F = l41Var11;
        k41 k41Var3 = k41.SAVED_TO_MUSIC;
        l41 l41Var12 = new l41("AUDIO", 11, "AudioSavedHint", 2131753894, k41Var3);
        G = l41Var12;
        l41 l41Var13 = new l41("AUDIOS", 12, "AudiosSavedHint", k41Var3);
        H = l41Var13;
        l41 l41Var14 = new l41("UNKNOWN", 13, "FileSavedHintLinked", 2131750787, k41Var2);
        I = l41Var14;
        l41 l41Var15 = new l41("UNKNOWNS", 14, "FilesSavedHintLinked", k41Var2);
        J = l41Var15;
        K = new l41[]{l41Var, l41Var2, l41Var3, l41Var4, l41Var5, l41Var6, l41Var7, l41Var8, l41Var9, l41Var10, l41Var11, l41Var12, l41Var13, l41Var14, l41Var15};
    }

    public l41(String str, int i, String str2, k41 k41Var) {
        this.a = str2;
        this.d = k41Var;
        this.b = 0;
        this.c = true;
    }

    public static l41 valueOf(String str) {
        return (l41) Enum.valueOf(l41.class, str);
    }

    public static l41[] values() {
        return (l41[]) K.clone();
    }

    public l41(String str, int i, String str2, int i2, k41 k41Var) {
        this.a = str2;
        this.b = i2;
        this.d = k41Var;
        this.c = false;
    }
}
