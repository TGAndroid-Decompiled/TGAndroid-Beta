package defpackage;
public final class nb5 {
    public static final nb5 H;
    public static final nb5 I;
    public static final nb5 J;
    public static final nb5 K;
    public static final nb5 L;
    public static final nb5 M;
    public static final nb5 N;
    public static final nb5 O;
    public static final nb5 P;
    public static final nb5 Q;
    public static final nb5 R;
    public static final nb5 S;
    public static final nb5 T;
    public static final nb5 U;
    public static final nb5 V;
    public static final nb5 W;
    public static final nb5[] X;
    public static final nb5 f;
    public static final nb5 h;
    public static final nb5 n;
    public static final nb5 r;
    public static final nb5 s;
    public static final nb5 w;
    public static final nb5 x;
    public static final nb5 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    nb5 EF9;
    nb5 EF1;

    static {
        nb5 nb5Var = new nb5("CONTACTS", 0, 2131624271);
        f = nb5Var;
        nb5 nb5Var2 = new nb5("NEWS", 1, 2131624286);
        h = nb5Var2;
        nb5 nb5Var3 = new nb5("CALLS", 2, 2131624265);
        n = nb5Var3;
        nb5 nb5Var4 = new nb5("CHATS", 3, 2131624266);
        r = nb5Var4;
        nb5 nb5Var5 = new nb5("SETTINGS", 4, 2131624291);
        s = nb5Var5;
        nb5 nb5Var6 = new nb5(5, 2131624267, 2131624268, "CHECKLIST");
        w = nb5Var6;
        nb5 nb5Var7 = new nb5(6, 2131624269, 2131624270, "COLORS");
        x = nb5Var7;
        nb5 nb5Var8 = new nb5(7, 2131624274, 2131624275, "FILES");
        y = nb5Var8;
        nb5 nb5Var9 = new nb5(8, 2131624276, 2131624277, "GALLERY");
        H = nb5Var9;
        nb5 nb5Var10 = new nb5(9, 2131624278, 2131624279, "GIFT");
        nb5 nb5Var11 = new nb5(10, 2131624280, 2131624281, "LOCATION");
        I = nb5Var11;
        nb5 nb5Var12 = new nb5(11, 2131624292, 2131624293, "STICKER");
        J = nb5Var12;
        nb5 nb5Var13 = new nb5(12, 2131624272, 2131624273, "EMOJI");
        K = nb5Var13;
        nb5 nb5Var14 = new nb5(13, 2131624282, 2131624283, "MODELS");
        L = nb5Var14;
        nb5 nb5Var15 = new nb5(14, 2131624284, 2131624285, "MUSIC");
        M = nb5Var15;
        nb5 nb5Var16 = new nb5(15, 2131624287, 2131624288, "POLL");
        N = nb5Var16;
        nb5 nb5Var17 = new nb5(16, 2131624294, 2131624295, "SYMBOLS");
        O = nb5Var17;
        nb5 nb5Var18 = new nb5(17, 2131624289, 2131624290, "REPLIES");
        P = nb5Var18;
        nb5 nb5Var19 = new nb5(18, 2131624296, 2131624297, "WALLET");
        nb5 nb5Var20 = new nb5();
        Q = nb5Var20;
        nb5 nb5Var21 = new nb5(20, 2131624263, 2131624264, "ARTICLE");
        R = nb5Var21;
        nb5 nb5Var22 = new nb5(21, 2131624057, 2131624058, "GRAM");
        S = nb5Var22;
        nb5 nb5Var23 = new nb5(22, 2131623944, 25, 49, "BOOSTS");
        T = nb5Var23;
        nb5 nb5Var24 = new nb5(23, 2131624109, 19, 45, "MONETIZATION");
        U = nb5Var24;
        nb5 nb5Var25 = new nb5(24, 2131624120, 20, 40, "STORIES_SAVED");
        V = nb5Var25;
        nb5 nb5Var26 = new nb5("STORIES_ARCHIVE", 25, 2131624119);
        W = nb5Var26;
        X = new nb5[]{nb5Var, nb5Var2, nb5Var3, nb5Var4, nb5Var5, nb5Var6, nb5Var7, nb5Var8, nb5Var9, nb5Var10, nb5Var11, nb5Var12, nb5Var13, nb5Var14, nb5Var15, nb5Var16, nb5Var17, nb5Var18, nb5Var19, nb5Var20, nb5Var21, nb5Var22, nb5Var23, nb5Var24, nb5Var25, nb5Var26};
    }

    public nb5() {
        this.c = 2131232811;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static nb5 valueOf(String str) {
        return (nb5) Enum.valueOf(nb5.class, str);
    }

    public static nb5[] values() {
        return (nb5[]) X.clone();
    }

    public nb5(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public nb5(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public nb5(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
