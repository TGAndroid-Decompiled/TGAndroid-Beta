package defpackage;
public final class c41 {
    public static final c41 E;
    public static final c41 F;
    public static final c41 G;
    public static final c41 H;
    public static final c41 I;
    public static final c41 J;
    public static final c41[] K;
    public static final c41 e;
    public static final c41 f;
    public static final c41 h;
    public static final c41 n;
    public static final c41 r;
    public static final c41 s;
    public static final c41 w;
    public static final c41 x;
    public static final c41 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final b41 d;

    static {
        b41 b41Var = b41.SAVED_TO_GALLERY;
        c41 c41Var = new c41("PHOTO", 0, "PhotoSavedHint", 2131746959, b41Var);
        e = c41Var;
        c41 c41Var2 = new c41("PHOTOS", 1, "PhotosSavedHint", b41Var);
        f = c41Var2;
        c41 c41Var3 = new c41("VIDEO", 2, "VideoSavedHint", 2131743205, b41Var);
        h = c41Var3;
        c41 c41Var4 = new c41("VIDEOS", 3, "VideosSavedHint", b41Var);
        n = c41Var4;
        c41 c41Var5 = new c41("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748556, b41Var);
        r = c41Var5;
        c41 c41Var6 = new c41("LIVEPHOTOS", 5, "LivePhotosSavedHint", b41Var);
        s = c41Var6;
        c41 c41Var7 = new c41("MEDIA", 6, "MediaSavedHint", b41Var);
        w = c41Var7;
        b41 b41Var2 = b41.SAVED_TO_DOWNLOADS;
        c41 c41Var8 = new c41("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746958, b41Var2);
        x = c41Var8;
        c41 c41Var9 = new c41("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131743204, b41Var2);
        y = c41Var9;
        c41 c41Var10 = new c41("GIF", 9, "GifSavedHint", 2131750399, b41.SAVED_TO_GIFS);
        E = c41Var10;
        c41 c41Var11 = new c41("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750398, b41Var2);
        F = c41Var11;
        b41 b41Var3 = b41.SAVED_TO_MUSIC;
        c41 c41Var12 = new c41("AUDIO", 11, "AudioSavedHint", 2131753869, b41Var3);
        G = c41Var12;
        c41 c41Var13 = new c41("AUDIOS", 12, "AudiosSavedHint", b41Var3);
        H = c41Var13;
        c41 c41Var14 = new c41("UNKNOWN", 13, "FileSavedHintLinked", 2131750761, b41Var2);
        I = c41Var14;
        c41 c41Var15 = new c41("UNKNOWNS", 14, "FilesSavedHintLinked", b41Var2);
        J = c41Var15;
        K = new c41[]{c41Var, c41Var2, c41Var3, c41Var4, c41Var5, c41Var6, c41Var7, c41Var8, c41Var9, c41Var10, c41Var11, c41Var12, c41Var13, c41Var14, c41Var15};
    }

    public c41(String str, int i, String str2, b41 b41Var) {
        this.a = str2;
        this.d = b41Var;
        this.b = 0;
        this.c = true;
    }

    public static c41 valueOf(String str) {
        return (c41) Enum.valueOf(c41.class, str);
    }

    public static c41[] values() {
        return (c41[]) K.clone();
    }

    public c41(String str, int i, String str2, int i2, b41 b41Var) {
        this.a = str2;
        this.b = i2;
        this.d = b41Var;
        this.c = false;
    }
}
