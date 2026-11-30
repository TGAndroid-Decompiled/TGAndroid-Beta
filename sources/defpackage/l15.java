package defpackage;
public final class l15 {
    public static final l15 E;
    public static final l15 F;
    public static final l15 G;
    public static final l15 H;
    public static final l15 I;
    public static final l15 J;
    public static final l15 K;
    public static final l15 L;
    public static final l15 M;
    public static final l15 N;
    public static final l15 O;
    public static final l15 P;
    public static final l15 Q;
    public static final l15 R;
    public static final l15 S;
    public static final l15 T;
    public static final l15[] U;
    public static final l15 f;
    public static final l15 h;
    public static final l15 n;
    public static final l15 r;
    public static final l15 s;
    public static final l15 w;
    public static final l15 x;
    public static final l15 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    l15 EF9;
    l15 EF1;

    static {
        l15 l15Var = new l15("CONTACTS", 0, 2131624256);
        f = l15Var;
        l15 l15Var2 = new l15("NEWS", 1, 2131624271);
        h = l15Var2;
        l15 l15Var3 = new l15("CALLS", 2, 2131624250);
        n = l15Var3;
        l15 l15Var4 = new l15("CHATS", 3, 2131624251);
        r = l15Var4;
        l15 l15Var5 = new l15("SETTINGS", 4, 2131624276);
        s = l15Var5;
        l15 l15Var6 = new l15(5, 2131624252, 2131624253, "CHECKLIST");
        w = l15Var6;
        l15 l15Var7 = new l15(6, 2131624254, 2131624255, "COLORS");
        x = l15Var7;
        l15 l15Var8 = new l15(7, 2131624259, 2131624260, "FILES");
        y = l15Var8;
        l15 l15Var9 = new l15(8, 2131624261, 2131624262, "GALLERY");
        E = l15Var9;
        l15 l15Var10 = new l15(9, 2131624263, 2131624264, "GIFT");
        l15 l15Var11 = new l15(10, 2131624265, 2131624266, "LOCATION");
        F = l15Var11;
        l15 l15Var12 = new l15(11, 2131624277, 2131624278, "STICKER");
        G = l15Var12;
        l15 l15Var13 = new l15(12, 2131624257, 2131624258, "EMOJI");
        H = l15Var13;
        l15 l15Var14 = new l15(13, 2131624267, 2131624268, "MODELS");
        I = l15Var14;
        l15 l15Var15 = new l15(14, 2131624269, 2131624270, "MUSIC");
        J = l15Var15;
        l15 l15Var16 = new l15(15, 2131624272, 2131624273, "POLL");
        K = l15Var16;
        l15 l15Var17 = new l15(16, 2131624279, 2131624280, "SYMBOLS");
        L = l15Var17;
        l15 l15Var18 = new l15(17, 2131624274, 2131624275, "REPLIES");
        M = l15Var18;
        l15 l15Var19 = new l15(18, 2131624281, 2131624282, "WALLET");
        l15 l15Var20 = new l15();
        N = l15Var20;
        l15 l15Var21 = new l15(20, 2131624248, 2131624249, "ARTICLE");
        O = l15Var21;
        l15 l15Var22 = new l15(21, 2131624041, 2131624042, "GRAM");
        P = l15Var22;
        l15 l15Var23 = new l15(22, 2131623944, 25, 49, "BOOSTS");
        Q = l15Var23;
        l15 l15Var24 = new l15(23, 2131624091, 19, 45, "MONETIZATION");
        R = l15Var24;
        l15 l15Var25 = new l15(24, 2131624102, 20, 40, "STORIES_SAVED");
        S = l15Var25;
        l15 l15Var26 = new l15("STORIES_ARCHIVE", 25, 2131624101);
        T = l15Var26;
        U = new l15[]{l15Var, l15Var2, l15Var3, l15Var4, l15Var5, l15Var6, l15Var7, l15Var8, l15Var9, l15Var10, l15Var11, l15Var12, l15Var13, l15Var14, l15Var15, l15Var16, l15Var17, l15Var18, l15Var19, l15Var20, l15Var21, l15Var22, l15Var23, l15Var24, l15Var25, l15Var26};
    }

    public l15() {
        this.c = 2131232798;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static l15 valueOf(String str) {
        return (l15) Enum.valueOf(l15.class, str);
    }

    public static l15[] values() {
        return (l15[]) U.clone();
    }

    public l15(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public l15(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public l15(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
