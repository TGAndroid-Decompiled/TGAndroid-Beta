package defpackage;
public final class f75 {
    public static final f75 H;
    public static final f75 I;
    public static final f75 J;
    public static final f75 K;
    public static final f75 L;
    public static final f75 M;
    public static final f75 N;
    public static final f75 O;
    public static final f75 P;
    public static final f75 Q;
    public static final f75 R;
    public static final f75 S;
    public static final f75 T;
    public static final f75 U;
    public static final f75 V;
    public static final f75 W;
    public static final f75[] X;
    public static final f75 f;
    public static final f75 h;
    public static final f75 n;
    public static final f75 r;
    public static final f75 s;
    public static final f75 w;
    public static final f75 x;
    public static final f75 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    f75 EF9;
    f75 EF1;

    static {
        f75 f75Var = new f75("CONTACTS", 0, 2131624271);
        f = f75Var;
        f75 f75Var2 = new f75("NEWS", 1, 2131624286);
        h = f75Var2;
        f75 f75Var3 = new f75("CALLS", 2, 2131624265);
        n = f75Var3;
        f75 f75Var4 = new f75("CHATS", 3, 2131624266);
        r = f75Var4;
        f75 f75Var5 = new f75("SETTINGS", 4, 2131624291);
        s = f75Var5;
        f75 f75Var6 = new f75(5, 2131624267, 2131624268, "CHECKLIST");
        w = f75Var6;
        f75 f75Var7 = new f75(6, 2131624269, 2131624270, "COLORS");
        x = f75Var7;
        f75 f75Var8 = new f75(7, 2131624274, 2131624275, "FILES");
        y = f75Var8;
        f75 f75Var9 = new f75(8, 2131624276, 2131624277, "GALLERY");
        H = f75Var9;
        f75 f75Var10 = new f75(9, 2131624278, 2131624279, "GIFT");
        f75 f75Var11 = new f75(10, 2131624280, 2131624281, "LOCATION");
        I = f75Var11;
        f75 f75Var12 = new f75(11, 2131624292, 2131624293, "STICKER");
        J = f75Var12;
        f75 f75Var13 = new f75(12, 2131624272, 2131624273, "EMOJI");
        K = f75Var13;
        f75 f75Var14 = new f75(13, 2131624282, 2131624283, "MODELS");
        L = f75Var14;
        f75 f75Var15 = new f75(14, 2131624284, 2131624285, "MUSIC");
        M = f75Var15;
        f75 f75Var16 = new f75(15, 2131624287, 2131624288, "POLL");
        N = f75Var16;
        f75 f75Var17 = new f75(16, 2131624294, 2131624295, "SYMBOLS");
        O = f75Var17;
        f75 f75Var18 = new f75(17, 2131624289, 2131624290, "REPLIES");
        P = f75Var18;
        f75 f75Var19 = new f75(18, 2131624296, 2131624297, "WALLET");
        f75 f75Var20 = new f75();
        Q = f75Var20;
        f75 f75Var21 = new f75(20, 2131624263, 2131624264, "ARTICLE");
        R = f75Var21;
        f75 f75Var22 = new f75(21, 2131624057, 2131624058, "GRAM");
        S = f75Var22;
        f75 f75Var23 = new f75(22, 2131623944, 25, 49, "BOOSTS");
        T = f75Var23;
        f75 f75Var24 = new f75(23, 2131624109, 19, 45, "MONETIZATION");
        U = f75Var24;
        f75 f75Var25 = new f75(24, 2131624120, 20, 40, "STORIES_SAVED");
        V = f75Var25;
        f75 f75Var26 = new f75("STORIES_ARCHIVE", 25, 2131624119);
        W = f75Var26;
        X = new f75[]{f75Var, f75Var2, f75Var3, f75Var4, f75Var5, f75Var6, f75Var7, f75Var8, f75Var9, f75Var10, f75Var11, f75Var12, f75Var13, f75Var14, f75Var15, f75Var16, f75Var17, f75Var18, f75Var19, f75Var20, f75Var21, f75Var22, f75Var23, f75Var24, f75Var25, f75Var26};
    }

    public f75() {
        this.c = 2131232811;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static f75 valueOf(String str) {
        return (f75) Enum.valueOf(f75.class, str);
    }

    public static f75[] values() {
        return (f75[]) X.clone();
    }

    public f75(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public f75(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public f75(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
