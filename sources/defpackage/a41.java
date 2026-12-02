package defpackage;
public final class a41 {
    public static final a41 E;
    public static final a41 F;
    public static final a41 G;
    public static final a41 H;
    public static final a41 I;
    public static final a41 J;
    public static final a41[] K;
    public static final a41 e;
    public static final a41 f;
    public static final a41 h;
    public static final a41 n;
    public static final a41 r;
    public static final a41 s;
    public static final a41 w;
    public static final a41 x;
    public static final a41 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final z31 d;

    static {
        z31 z31Var = z31.SAVED_TO_GALLERY;
        a41 a41Var = new a41("PHOTO", 0, "PhotoSavedHint", 2131746978, z31Var);
        e = a41Var;
        a41 a41Var2 = new a41("PHOTOS", 1, "PhotosSavedHint", z31Var);
        f = a41Var2;
        a41 a41Var3 = new a41("VIDEO", 2, "VideoSavedHint", 2131743223, z31Var);
        h = a41Var3;
        a41 a41Var4 = new a41("VIDEOS", 3, "VideosSavedHint", z31Var);
        n = a41Var4;
        a41 a41Var5 = new a41("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748577, z31Var);
        r = a41Var5;
        a41 a41Var6 = new a41("LIVEPHOTOS", 5, "LivePhotosSavedHint", z31Var);
        s = a41Var6;
        a41 a41Var7 = new a41("MEDIA", 6, "MediaSavedHint", z31Var);
        w = a41Var7;
        z31 z31Var2 = z31.SAVED_TO_DOWNLOADS;
        a41 a41Var8 = new a41("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746977, z31Var2);
        x = a41Var8;
        a41 a41Var9 = new a41("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131743222, z31Var2);
        y = a41Var9;
        a41 a41Var10 = new a41("GIF", 9, "GifSavedHint", 2131750423, z31.SAVED_TO_GIFS);
        E = a41Var10;
        a41 a41Var11 = new a41("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750422, z31Var2);
        F = a41Var11;
        z31 z31Var3 = z31.SAVED_TO_MUSIC;
        a41 a41Var12 = new a41("AUDIO", 11, "AudioSavedHint", 2131753893, z31Var3);
        G = a41Var12;
        a41 a41Var13 = new a41("AUDIOS", 12, "AudiosSavedHint", z31Var3);
        H = a41Var13;
        a41 a41Var14 = new a41("UNKNOWN", 13, "FileSavedHintLinked", 2131750785, z31Var2);
        I = a41Var14;
        a41 a41Var15 = new a41("UNKNOWNS", 14, "FilesSavedHintLinked", z31Var2);
        J = a41Var15;
        K = new a41[]{a41Var, a41Var2, a41Var3, a41Var4, a41Var5, a41Var6, a41Var7, a41Var8, a41Var9, a41Var10, a41Var11, a41Var12, a41Var13, a41Var14, a41Var15};
    }

    public a41(String str, int i, String str2, z31 z31Var) {
        this.a = str2;
        this.d = z31Var;
        this.b = 0;
        this.c = true;
    }

    public static a41 valueOf(String str) {
        return (a41) Enum.valueOf(a41.class, str);
    }

    public static a41[] values() {
        return (a41[]) K.clone();
    }

    public a41(String str, int i, String str2, int i2, z31 z31Var) {
        this.a = str2;
        this.b = i2;
        this.d = z31Var;
        this.c = false;
    }
}
