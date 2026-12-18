package defpackage;
public final class c51 {
    public static final c51 H;
    public static final c51 I;
    public static final c51 J;
    public static final c51 K;
    public static final c51 L;
    public static final c51 M;
    public static final c51[] N;
    public static final c51 e;
    public static final c51 f;
    public static final c51 h;
    public static final c51 n;
    public static final c51 r;
    public static final c51 s;
    public static final c51 w;
    public static final c51 x;
    public static final c51 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final b51 d;

    static {
        b51 b51Var = b51.SAVED_TO_GALLERY;
        c51 c51Var = new c51("PHOTO", 0, "PhotoSavedHint", 2131746870, b51Var);
        e = c51Var;
        c51 c51Var2 = new c51("PHOTOS", 1, "PhotosSavedHint", b51Var);
        f = c51Var2;
        c51 c51Var3 = new c51("VIDEO", 2, "VideoSavedHint", 2131743104, b51Var);
        h = c51Var3;
        c51 c51Var4 = new c51("VIDEOS", 3, "VideosSavedHint", b51Var);
        n = c51Var4;
        c51 c51Var5 = new c51("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748516, b51Var);
        r = c51Var5;
        c51 c51Var6 = new c51("LIVEPHOTOS", 5, "LivePhotosSavedHint", b51Var);
        s = c51Var6;
        c51 c51Var7 = new c51("MEDIA", 6, "MediaSavedHint", b51Var);
        w = c51Var7;
        b51 b51Var2 = b51.SAVED_TO_DOWNLOADS;
        c51 c51Var8 = new c51("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746869, b51Var2);
        x = c51Var8;
        c51 c51Var9 = new c51("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131743103, b51Var2);
        y = c51Var9;
        c51 c51Var10 = new c51("GIF", 9, "GifSavedHint", 2131750397, b51.SAVED_TO_GIFS);
        H = c51Var10;
        c51 c51Var11 = new c51("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750396, b51Var2);
        I = c51Var11;
        b51 b51Var3 = b51.SAVED_TO_MUSIC;
        c51 c51Var12 = new c51("AUDIO", 11, "AudioSavedHint", 2131753894, b51Var3);
        J = c51Var12;
        c51 c51Var13 = new c51("AUDIOS", 12, "AudiosSavedHint", b51Var3);
        K = c51Var13;
        c51 c51Var14 = new c51("UNKNOWN", 13, "FileSavedHintLinked", 2131750787, b51Var2);
        L = c51Var14;
        c51 c51Var15 = new c51("UNKNOWNS", 14, "FilesSavedHintLinked", b51Var2);
        M = c51Var15;
        N = new c51[]{c51Var, c51Var2, c51Var3, c51Var4, c51Var5, c51Var6, c51Var7, c51Var8, c51Var9, c51Var10, c51Var11, c51Var12, c51Var13, c51Var14, c51Var15};
    }

    public c51(String str, int i, String str2, b51 b51Var) {
        this.a = str2;
        this.d = b51Var;
        this.b = 0;
        this.c = true;
    }

    public static c51 valueOf(String str) {
        return (c51) Enum.valueOf(c51.class, str);
    }

    public static c51[] values() {
        return (c51[]) N.clone();
    }

    public c51(String str, int i, String str2, int i2, b51 b51Var) {
        this.a = str2;
        this.b = i2;
        this.d = b51Var;
        this.c = false;
    }
}
