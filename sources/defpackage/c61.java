package defpackage;
public final class c61 {
    public static final c61 H;
    public static final c61 I;
    public static final c61 J;
    public static final c61 K;
    public static final c61 L;
    public static final c61 M;
    public static final c61[] N;
    public static final c61 e;
    public static final c61 f;
    public static final c61 h;
    public static final c61 n;
    public static final c61 r;
    public static final c61 s;
    public static final c61 w;
    public static final c61 x;
    public static final c61 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final b61 d;

    static {
        b61 b61Var = b61.SAVED_TO_GALLERY;
        c61 c61Var = new c61("PHOTO", 0, "PhotoSavedHint", 2131746826, b61Var);
        e = c61Var;
        c61 c61Var2 = new c61("PHOTOS", 1, "PhotosSavedHint", b61Var);
        f = c61Var2;
        c61 c61Var3 = new c61("VIDEO", 2, "VideoSavedHint", 2131743028, b61Var);
        h = c61Var3;
        c61 c61Var4 = new c61("VIDEOS", 3, "VideosSavedHint", b61Var);
        n = c61Var4;
        c61 c61Var5 = new c61("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748470, b61Var);
        r = c61Var5;
        c61 c61Var6 = new c61("LIVEPHOTOS", 5, "LivePhotosSavedHint", b61Var);
        s = c61Var6;
        c61 c61Var7 = new c61("MEDIA", 6, "MediaSavedHint", b61Var);
        w = c61Var7;
        b61 b61Var2 = b61.SAVED_TO_DOWNLOADS;
        c61 c61Var8 = new c61("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746825, b61Var2);
        x = c61Var8;
        c61 c61Var9 = new c61("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131743027, b61Var2);
        y = c61Var9;
        c61 c61Var10 = new c61("GIF", 9, "GifSavedHint", 2131750351, b61.SAVED_TO_GIFS);
        H = c61Var10;
        c61 c61Var11 = new c61("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750350, b61Var2);
        I = c61Var11;
        b61 b61Var3 = b61.SAVED_TO_MUSIC;
        c61 c61Var12 = new c61("AUDIO", 11, "AudioSavedHint", 2131753862, b61Var3);
        J = c61Var12;
        c61 c61Var13 = new c61("AUDIOS", 12, "AudiosSavedHint", b61Var3);
        K = c61Var13;
        c61 c61Var14 = new c61("UNKNOWN", 13, "FileSavedHintLinked", 2131750751, b61Var2);
        L = c61Var14;
        c61 c61Var15 = new c61("UNKNOWNS", 14, "FilesSavedHintLinked", b61Var2);
        M = c61Var15;
        N = new c61[]{c61Var, c61Var2, c61Var3, c61Var4, c61Var5, c61Var6, c61Var7, c61Var8, c61Var9, c61Var10, c61Var11, c61Var12, c61Var13, c61Var14, c61Var15};
    }

    public c61(String str, int i, String str2, b61 b61Var) {
        this.a = str2;
        this.d = b61Var;
        this.b = 0;
        this.c = true;
    }

    public static c61 valueOf(String str) {
        return (c61) Enum.valueOf(c61.class, str);
    }

    public static c61[] values() {
        return (c61[]) N.clone();
    }

    public c61(String str, int i, String str2, int i2, b61 b61Var) {
        this.a = str2;
        this.b = i2;
        this.d = b61Var;
        this.c = false;
    }
}
