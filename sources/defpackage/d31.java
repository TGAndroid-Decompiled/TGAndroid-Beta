package defpackage;
public final class d31 {
    public static final d31 E;
    public static final d31 F;
    public static final d31 G;
    public static final d31 H;
    public static final d31 I;
    public static final d31 J;
    public static final d31[] K;
    public static final d31 e;
    public static final d31 f;
    public static final d31 h;
    public static final d31 n;
    public static final d31 r;
    public static final d31 s;
    public static final d31 w;
    public static final d31 x;
    public static final d31 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final c31 d;

    static {
        c31 c31Var = c31.SAVED_TO_GALLERY;
        d31 d31Var = new d31("PHOTO", 0, "PhotoSavedHint", 2131746983, c31Var);
        e = d31Var;
        d31 d31Var2 = new d31("PHOTOS", 1, "PhotosSavedHint", c31Var);
        f = d31Var2;
        d31 d31Var3 = new d31("VIDEO", 2, "VideoSavedHint", 2131743229, c31Var);
        h = d31Var3;
        d31 d31Var4 = new d31("VIDEOS", 3, "VideosSavedHint", c31Var);
        n = d31Var4;
        d31 d31Var5 = new d31("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748580, c31Var);
        r = d31Var5;
        d31 d31Var6 = new d31("LIVEPHOTOS", 5, "LivePhotosSavedHint", c31Var);
        s = d31Var6;
        d31 d31Var7 = new d31("MEDIA", 6, "MediaSavedHint", c31Var);
        w = d31Var7;
        c31 c31Var2 = c31.SAVED_TO_DOWNLOADS;
        d31 d31Var8 = new d31("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746982, c31Var2);
        x = d31Var8;
        d31 d31Var9 = new d31("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131743228, c31Var2);
        y = d31Var9;
        d31 d31Var10 = new d31("GIF", 9, "GifSavedHint", 2131750423, c31.SAVED_TO_GIFS);
        E = d31Var10;
        d31 d31Var11 = new d31("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750422, c31Var2);
        F = d31Var11;
        c31 c31Var3 = c31.SAVED_TO_MUSIC;
        d31 d31Var12 = new d31("AUDIO", 11, "AudioSavedHint", 2131753893, c31Var3);
        G = d31Var12;
        d31 d31Var13 = new d31("AUDIOS", 12, "AudiosSavedHint", c31Var3);
        H = d31Var13;
        d31 d31Var14 = new d31("UNKNOWN", 13, "FileSavedHintLinked", 2131750785, c31Var2);
        I = d31Var14;
        d31 d31Var15 = new d31("UNKNOWNS", 14, "FilesSavedHintLinked", c31Var2);
        J = d31Var15;
        K = new d31[]{d31Var, d31Var2, d31Var3, d31Var4, d31Var5, d31Var6, d31Var7, d31Var8, d31Var9, d31Var10, d31Var11, d31Var12, d31Var13, d31Var14, d31Var15};
    }

    public d31(String str, int i, String str2, c31 c31Var) {
        this.a = str2;
        this.d = c31Var;
        this.b = 0;
        this.c = true;
    }

    public static d31 valueOf(String str) {
        return (d31) Enum.valueOf(d31.class, str);
    }

    public static d31[] values() {
        return (d31[]) K.clone();
    }

    public d31(String str, int i, String str2, int i2, c31 c31Var) {
        this.a = str2;
        this.b = i2;
        this.d = c31Var;
        this.c = false;
    }
}
