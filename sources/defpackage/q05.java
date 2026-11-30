package defpackage;
public final class q05 {
    public static final q05 E;
    public static final q05 F;
    public static final q05 G;
    public static final q05 H;
    public static final q05 I;
    public static final q05 J;
    public static final q05 K;
    public static final q05 L;
    public static final q05 M;
    public static final q05 N;
    public static final q05 O;
    public static final q05 P;
    public static final q05 Q;
    public static final q05 R;
    public static final q05 S;
    public static final q05 T;
    public static final q05[] U;
    public static final q05 f;
    public static final q05 h;
    public static final q05 n;
    public static final q05 r;
    public static final q05 s;
    public static final q05 w;
    public static final q05 x;
    public static final q05 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    q05 EF9;
    q05 EF1;

    static {
        q05 q05Var = new q05("CONTACTS", 0, 2131624256);
        f = q05Var;
        q05 q05Var2 = new q05("NEWS", 1, 2131624271);
        h = q05Var2;
        q05 q05Var3 = new q05("CALLS", 2, 2131624250);
        n = q05Var3;
        q05 q05Var4 = new q05("CHATS", 3, 2131624251);
        r = q05Var4;
        q05 q05Var5 = new q05("SETTINGS", 4, 2131624276);
        s = q05Var5;
        q05 q05Var6 = new q05(5, 2131624252, 2131624253, "CHECKLIST");
        w = q05Var6;
        q05 q05Var7 = new q05(6, 2131624254, 2131624255, "COLORS");
        x = q05Var7;
        q05 q05Var8 = new q05(7, 2131624259, 2131624260, "FILES");
        y = q05Var8;
        q05 q05Var9 = new q05(8, 2131624261, 2131624262, "GALLERY");
        E = q05Var9;
        q05 q05Var10 = new q05(9, 2131624263, 2131624264, "GIFT");
        q05 q05Var11 = new q05(10, 2131624265, 2131624266, "LOCATION");
        F = q05Var11;
        q05 q05Var12 = new q05(11, 2131624277, 2131624278, "STICKER");
        G = q05Var12;
        q05 q05Var13 = new q05(12, 2131624257, 2131624258, "EMOJI");
        H = q05Var13;
        q05 q05Var14 = new q05(13, 2131624267, 2131624268, "MODELS");
        I = q05Var14;
        q05 q05Var15 = new q05(14, 2131624269, 2131624270, "MUSIC");
        J = q05Var15;
        q05 q05Var16 = new q05(15, 2131624272, 2131624273, "POLL");
        K = q05Var16;
        q05 q05Var17 = new q05(16, 2131624279, 2131624280, "SYMBOLS");
        L = q05Var17;
        q05 q05Var18 = new q05(17, 2131624274, 2131624275, "REPLIES");
        M = q05Var18;
        q05 q05Var19 = new q05(18, 2131624281, 2131624282, "WALLET");
        q05 q05Var20 = new q05();
        N = q05Var20;
        q05 q05Var21 = new q05(20, 2131624248, 2131624249, "ARTICLE");
        O = q05Var21;
        q05 q05Var22 = new q05(21, 2131624041, 2131624042, "GRAM");
        P = q05Var22;
        q05 q05Var23 = new q05(22, 2131623944, 25, 49, "BOOSTS");
        Q = q05Var23;
        q05 q05Var24 = new q05(23, 2131624091, 19, 45, "MONETIZATION");
        R = q05Var24;
        q05 q05Var25 = new q05(24, 2131624102, 20, 40, "STORIES_SAVED");
        S = q05Var25;
        q05 q05Var26 = new q05("STORIES_ARCHIVE", 25, 2131624101);
        T = q05Var26;
        U = new q05[]{q05Var, q05Var2, q05Var3, q05Var4, q05Var5, q05Var6, q05Var7, q05Var8, q05Var9, q05Var10, q05Var11, q05Var12, q05Var13, q05Var14, q05Var15, q05Var16, q05Var17, q05Var18, q05Var19, q05Var20, q05Var21, q05Var22, q05Var23, q05Var24, q05Var25, q05Var26};
    }

    public q05() {
        this.c = 2131232798;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static q05 valueOf(String str) {
        return (q05) Enum.valueOf(q05.class, str);
    }

    public static q05[] values() {
        return (q05[]) U.clone();
    }

    public q05(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public q05(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public q05(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
