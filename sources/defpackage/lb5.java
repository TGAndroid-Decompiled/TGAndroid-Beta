package defpackage;
public final class lb5 {
    public static final lb5 H;
    public static final lb5 I;
    public static final lb5 J;
    public static final lb5 K;
    public static final lb5 L;
    public static final lb5 M;
    public static final lb5 N;
    public static final lb5 O;
    public static final lb5 P;
    public static final lb5 Q;
    public static final lb5 R;
    public static final lb5 S;
    public static final lb5 T;
    public static final lb5 U;
    public static final lb5 V;
    public static final lb5 W;
    public static final lb5[] X;
    public static final lb5 f;
    public static final lb5 h;
    public static final lb5 n;
    public static final lb5 r;
    public static final lb5 s;
    public static final lb5 w;
    public static final lb5 x;
    public static final lb5 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    lb5 EF9;
    lb5 EF1;

    static {
        lb5 lb5Var = new lb5("CONTACTS", 0, 2131624271);
        f = lb5Var;
        lb5 lb5Var2 = new lb5("NEWS", 1, 2131624286);
        h = lb5Var2;
        lb5 lb5Var3 = new lb5("CALLS", 2, 2131624265);
        n = lb5Var3;
        lb5 lb5Var4 = new lb5("CHATS", 3, 2131624266);
        r = lb5Var4;
        lb5 lb5Var5 = new lb5("SETTINGS", 4, 2131624291);
        s = lb5Var5;
        lb5 lb5Var6 = new lb5(5, 2131624267, 2131624268, "CHECKLIST");
        w = lb5Var6;
        lb5 lb5Var7 = new lb5(6, 2131624269, 2131624270, "COLORS");
        x = lb5Var7;
        lb5 lb5Var8 = new lb5(7, 2131624274, 2131624275, "FILES");
        y = lb5Var8;
        lb5 lb5Var9 = new lb5(8, 2131624276, 2131624277, "GALLERY");
        H = lb5Var9;
        lb5 lb5Var10 = new lb5(9, 2131624278, 2131624279, "GIFT");
        lb5 lb5Var11 = new lb5(10, 2131624280, 2131624281, "LOCATION");
        I = lb5Var11;
        lb5 lb5Var12 = new lb5(11, 2131624292, 2131624293, "STICKER");
        J = lb5Var12;
        lb5 lb5Var13 = new lb5(12, 2131624272, 2131624273, "EMOJI");
        K = lb5Var13;
        lb5 lb5Var14 = new lb5(13, 2131624282, 2131624283, "MODELS");
        L = lb5Var14;
        lb5 lb5Var15 = new lb5(14, 2131624284, 2131624285, "MUSIC");
        M = lb5Var15;
        lb5 lb5Var16 = new lb5(15, 2131624287, 2131624288, "POLL");
        N = lb5Var16;
        lb5 lb5Var17 = new lb5(16, 2131624294, 2131624295, "SYMBOLS");
        O = lb5Var17;
        lb5 lb5Var18 = new lb5(17, 2131624289, 2131624290, "REPLIES");
        P = lb5Var18;
        lb5 lb5Var19 = new lb5(18, 2131624296, 2131624297, "WALLET");
        lb5 lb5Var20 = new lb5();
        Q = lb5Var20;
        lb5 lb5Var21 = new lb5(20, 2131624263, 2131624264, "ARTICLE");
        R = lb5Var21;
        lb5 lb5Var22 = new lb5(21, 2131624057, 2131624058, "GRAM");
        S = lb5Var22;
        lb5 lb5Var23 = new lb5(22, 2131623944, 25, 49, "BOOSTS");
        T = lb5Var23;
        lb5 lb5Var24 = new lb5(23, 2131624109, 19, 45, "MONETIZATION");
        U = lb5Var24;
        lb5 lb5Var25 = new lb5(24, 2131624120, 20, 40, "STORIES_SAVED");
        V = lb5Var25;
        lb5 lb5Var26 = new lb5("STORIES_ARCHIVE", 25, 2131624119);
        W = lb5Var26;
        X = new lb5[]{lb5Var, lb5Var2, lb5Var3, lb5Var4, lb5Var5, lb5Var6, lb5Var7, lb5Var8, lb5Var9, lb5Var10, lb5Var11, lb5Var12, lb5Var13, lb5Var14, lb5Var15, lb5Var16, lb5Var17, lb5Var18, lb5Var19, lb5Var20, lb5Var21, lb5Var22, lb5Var23, lb5Var24, lb5Var25, lb5Var26};
    }

    public lb5() {
        this.c = 2131232811;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static lb5 valueOf(String str) {
        return (lb5) Enum.valueOf(lb5.class, str);
    }

    public static lb5[] values() {
        return (lb5[]) X.clone();
    }

    public lb5(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public lb5(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public lb5(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
