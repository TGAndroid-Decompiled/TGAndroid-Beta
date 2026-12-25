package defpackage;
public final class a61 {
    public static final a61 H;
    public static final a61 I;
    public static final a61 J;
    public static final a61 K;
    public static final a61 L;
    public static final a61 M;
    public static final a61[] N;
    public static final a61 e;
    public static final a61 f;
    public static final a61 h;
    public static final a61 n;
    public static final a61 r;
    public static final a61 s;
    public static final a61 w;
    public static final a61 x;
    public static final a61 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final z51 d;

    static {
        z51 z51Var = z51.SAVED_TO_GALLERY;
        a61 a61Var = new a61("PHOTO", 0, "PhotoSavedHint", 2131746829, z51Var);
        e = a61Var;
        a61 a61Var2 = new a61("PHOTOS", 1, "PhotosSavedHint", z51Var);
        f = a61Var2;
        a61 a61Var3 = new a61("VIDEO", 2, "VideoSavedHint", 2131743031, z51Var);
        h = a61Var3;
        a61 a61Var4 = new a61("VIDEOS", 3, "VideosSavedHint", z51Var);
        n = a61Var4;
        a61 a61Var5 = new a61("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748473, z51Var);
        r = a61Var5;
        a61 a61Var6 = new a61("LIVEPHOTOS", 5, "LivePhotosSavedHint", z51Var);
        s = a61Var6;
        a61 a61Var7 = new a61("MEDIA", 6, "MediaSavedHint", z51Var);
        w = a61Var7;
        z51 z51Var2 = z51.SAVED_TO_DOWNLOADS;
        a61 a61Var8 = new a61("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746828, z51Var2);
        x = a61Var8;
        a61 a61Var9 = new a61("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131743030, z51Var2);
        y = a61Var9;
        a61 a61Var10 = new a61("GIF", 9, "GifSavedHint", 2131750350, z51.SAVED_TO_GIFS);
        H = a61Var10;
        a61 a61Var11 = new a61("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750349, z51Var2);
        I = a61Var11;
        z51 z51Var3 = z51.SAVED_TO_MUSIC;
        a61 a61Var12 = new a61("AUDIO", 11, "AudioSavedHint", 2131753862, z51Var3);
        J = a61Var12;
        a61 a61Var13 = new a61("AUDIOS", 12, "AudiosSavedHint", z51Var3);
        K = a61Var13;
        a61 a61Var14 = new a61("UNKNOWN", 13, "FileSavedHintLinked", 2131750751, z51Var2);
        L = a61Var14;
        a61 a61Var15 = new a61("UNKNOWNS", 14, "FilesSavedHintLinked", z51Var2);
        M = a61Var15;
        N = new a61[]{a61Var, a61Var2, a61Var3, a61Var4, a61Var5, a61Var6, a61Var7, a61Var8, a61Var9, a61Var10, a61Var11, a61Var12, a61Var13, a61Var14, a61Var15};
    }

    public a61(String str, int i, String str2, z51 z51Var) {
        this.a = str2;
        this.d = z51Var;
        this.b = 0;
        this.c = true;
    }

    public static a61 valueOf(String str) {
        return (a61) Enum.valueOf(a61.class, str);
    }

    public static a61[] values() {
        return (a61[]) N.clone();
    }

    public a61(String str, int i, String str2, int i2, z51 z51Var) {
        this.a = str2;
        this.b = i2;
        this.d = z51Var;
        this.c = false;
    }
}
