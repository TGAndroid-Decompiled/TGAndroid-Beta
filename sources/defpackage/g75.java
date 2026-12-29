package defpackage;
public final class g75 {
    public static final g75 H;
    public static final g75 I;
    public static final g75 J;
    public static final g75 K;
    public static final g75 L;
    public static final g75 M;
    public static final g75 N;
    public static final g75 O;
    public static final g75 P;
    public static final g75 Q;
    public static final g75 R;
    public static final g75 S;
    public static final g75 T;
    public static final g75 U;
    public static final g75 V;
    public static final g75 W;
    public static final g75[] X;
    public static final g75 f;
    public static final g75 h;
    public static final g75 n;
    public static final g75 r;
    public static final g75 s;
    public static final g75 w;
    public static final g75 x;
    public static final g75 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    g75 EF9;
    g75 EF1;

    static {
        g75 g75Var = new g75("CONTACTS", 0, 2131624271);
        f = g75Var;
        g75 g75Var2 = new g75("NEWS", 1, 2131624286);
        h = g75Var2;
        g75 g75Var3 = new g75("CALLS", 2, 2131624265);
        n = g75Var3;
        g75 g75Var4 = new g75("CHATS", 3, 2131624266);
        r = g75Var4;
        g75 g75Var5 = new g75("SETTINGS", 4, 2131624291);
        s = g75Var5;
        g75 g75Var6 = new g75(5, 2131624267, 2131624268, "CHECKLIST");
        w = g75Var6;
        g75 g75Var7 = new g75(6, 2131624269, 2131624270, "COLORS");
        x = g75Var7;
        g75 g75Var8 = new g75(7, 2131624274, 2131624275, "FILES");
        y = g75Var8;
        g75 g75Var9 = new g75(8, 2131624276, 2131624277, "GALLERY");
        H = g75Var9;
        g75 g75Var10 = new g75(9, 2131624278, 2131624279, "GIFT");
        g75 g75Var11 = new g75(10, 2131624280, 2131624281, "LOCATION");
        I = g75Var11;
        g75 g75Var12 = new g75(11, 2131624292, 2131624293, "STICKER");
        J = g75Var12;
        g75 g75Var13 = new g75(12, 2131624272, 2131624273, "EMOJI");
        K = g75Var13;
        g75 g75Var14 = new g75(13, 2131624282, 2131624283, "MODELS");
        L = g75Var14;
        g75 g75Var15 = new g75(14, 2131624284, 2131624285, "MUSIC");
        M = g75Var15;
        g75 g75Var16 = new g75(15, 2131624287, 2131624288, "POLL");
        N = g75Var16;
        g75 g75Var17 = new g75(16, 2131624294, 2131624295, "SYMBOLS");
        O = g75Var17;
        g75 g75Var18 = new g75(17, 2131624289, 2131624290, "REPLIES");
        P = g75Var18;
        g75 g75Var19 = new g75(18, 2131624296, 2131624297, "WALLET");
        g75 g75Var20 = new g75();
        Q = g75Var20;
        g75 g75Var21 = new g75(20, 2131624263, 2131624264, "ARTICLE");
        R = g75Var21;
        g75 g75Var22 = new g75(21, 2131624057, 2131624058, "GRAM");
        S = g75Var22;
        g75 g75Var23 = new g75(22, 2131623944, 25, 49, "BOOSTS");
        T = g75Var23;
        g75 g75Var24 = new g75(23, 2131624109, 19, 45, "MONETIZATION");
        U = g75Var24;
        g75 g75Var25 = new g75(24, 2131624120, 20, 40, "STORIES_SAVED");
        V = g75Var25;
        g75 g75Var26 = new g75("STORIES_ARCHIVE", 25, 2131624119);
        W = g75Var26;
        X = new g75[]{g75Var, g75Var2, g75Var3, g75Var4, g75Var5, g75Var6, g75Var7, g75Var8, g75Var9, g75Var10, g75Var11, g75Var12, g75Var13, g75Var14, g75Var15, g75Var16, g75Var17, g75Var18, g75Var19, g75Var20, g75Var21, g75Var22, g75Var23, g75Var24, g75Var25, g75Var26};
    }

    public g75() {
        this.c = 2131232811;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static g75 valueOf(String str) {
        return (g75) Enum.valueOf(g75.class, str);
    }

    public static g75[] values() {
        return (g75[]) X.clone();
    }

    public g75(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public g75(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public g75(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
