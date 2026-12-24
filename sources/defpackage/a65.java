package defpackage;
public final class a65 {
    public static final a65 E;
    public static final a65 F;
    public static final a65 G;
    public static final a65 H;
    public static final a65 I;
    public static final a65 J;
    public static final a65 K;
    public static final a65 L;
    public static final a65 M;
    public static final a65 N;
    public static final a65 O;
    public static final a65 P;
    public static final a65 Q;
    public static final a65 R;
    public static final a65 S;
    public static final a65 T;
    public static final a65[] U;
    public static final a65 f;
    public static final a65 h;
    public static final a65 n;
    public static final a65 r;
    public static final a65 s;
    public static final a65 w;
    public static final a65 x;
    public static final a65 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    a65 EF9;
    a65 EF1;

    static {
        a65 a65Var = new a65("CONTACTS", 0, 2131624258);
        f = a65Var;
        a65 a65Var2 = new a65("NEWS", 1, 2131624273);
        h = a65Var2;
        a65 a65Var3 = new a65("CALLS", 2, 2131624252);
        n = a65Var3;
        a65 a65Var4 = new a65("CHATS", 3, 2131624253);
        r = a65Var4;
        a65 a65Var5 = new a65("SETTINGS", 4, 2131624278);
        s = a65Var5;
        a65 a65Var6 = new a65(5, 2131624254, 2131624255, "CHECKLIST");
        w = a65Var6;
        a65 a65Var7 = new a65(6, 2131624256, 2131624257, "COLORS");
        x = a65Var7;
        a65 a65Var8 = new a65(7, 2131624261, 2131624262, "FILES");
        y = a65Var8;
        a65 a65Var9 = new a65(8, 2131624263, 2131624264, "GALLERY");
        E = a65Var9;
        a65 a65Var10 = new a65(9, 2131624265, 2131624266, "GIFT");
        a65 a65Var11 = new a65(10, 2131624267, 2131624268, "LOCATION");
        F = a65Var11;
        a65 a65Var12 = new a65(11, 2131624279, 2131624280, "STICKER");
        G = a65Var12;
        a65 a65Var13 = new a65(12, 2131624259, 2131624260, "EMOJI");
        H = a65Var13;
        a65 a65Var14 = new a65(13, 2131624269, 2131624270, "MODELS");
        I = a65Var14;
        a65 a65Var15 = new a65(14, 2131624271, 2131624272, "MUSIC");
        J = a65Var15;
        a65 a65Var16 = new a65(15, 2131624274, 2131624275, "POLL");
        K = a65Var16;
        a65 a65Var17 = new a65(16, 2131624281, 2131624282, "SYMBOLS");
        L = a65Var17;
        a65 a65Var18 = new a65(17, 2131624276, 2131624277, "REPLIES");
        M = a65Var18;
        a65 a65Var19 = new a65(18, 2131624283, 2131624284, "WALLET");
        a65 a65Var20 = new a65();
        N = a65Var20;
        a65 a65Var21 = new a65(20, 2131624250, 2131624251, "ARTICLE");
        O = a65Var21;
        a65 a65Var22 = new a65(21, 2131624043, 2131624044, "GRAM");
        P = a65Var22;
        a65 a65Var23 = new a65(22, 2131623944, 25, 49, "BOOSTS");
        Q = a65Var23;
        a65 a65Var24 = new a65(23, 2131624093, 19, 45, "MONETIZATION");
        R = a65Var24;
        a65 a65Var25 = new a65(24, 2131624104, 20, 40, "STORIES_SAVED");
        S = a65Var25;
        a65 a65Var26 = new a65("STORIES_ARCHIVE", 25, 2131624103);
        T = a65Var26;
        U = new a65[]{a65Var, a65Var2, a65Var3, a65Var4, a65Var5, a65Var6, a65Var7, a65Var8, a65Var9, a65Var10, a65Var11, a65Var12, a65Var13, a65Var14, a65Var15, a65Var16, a65Var17, a65Var18, a65Var19, a65Var20, a65Var21, a65Var22, a65Var23, a65Var24, a65Var25, a65Var26};
    }

    public a65() {
        this.c = 2131232810;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static a65 valueOf(String str) {
        return (a65) Enum.valueOf(a65.class, str);
    }

    public static a65[] values() {
        return (a65[]) U.clone();
    }

    public a65(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public a65(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public a65(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
