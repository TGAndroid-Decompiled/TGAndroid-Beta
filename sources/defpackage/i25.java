package defpackage;
public final class i25 {
    public static final i25 E;
    public static final i25 F;
    public static final i25 G;
    public static final i25 H;
    public static final i25 I;
    public static final i25 J;
    public static final i25 K;
    public static final i25 L;
    public static final i25 M;
    public static final i25 N;
    public static final i25 O;
    public static final i25 P;
    public static final i25 Q;
    public static final i25 R;
    public static final i25 S;
    public static final i25 T;
    public static final i25[] U;
    public static final i25 f;
    public static final i25 h;
    public static final i25 n;
    public static final i25 r;
    public static final i25 s;
    public static final i25 w;
    public static final i25 x;
    public static final i25 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    i25 EF9;
    i25 EF1;

    static {
        i25 i25Var = new i25("CONTACTS", 0, 2131624256);
        f = i25Var;
        i25 i25Var2 = new i25("NEWS", 1, 2131624271);
        h = i25Var2;
        i25 i25Var3 = new i25("CALLS", 2, 2131624250);
        n = i25Var3;
        i25 i25Var4 = new i25("CHATS", 3, 2131624251);
        r = i25Var4;
        i25 i25Var5 = new i25("SETTINGS", 4, 2131624276);
        s = i25Var5;
        i25 i25Var6 = new i25(5, 2131624252, 2131624253, "CHECKLIST");
        w = i25Var6;
        i25 i25Var7 = new i25(6, 2131624254, 2131624255, "COLORS");
        x = i25Var7;
        i25 i25Var8 = new i25(7, 2131624259, 2131624260, "FILES");
        y = i25Var8;
        i25 i25Var9 = new i25(8, 2131624261, 2131624262, "GALLERY");
        E = i25Var9;
        i25 i25Var10 = new i25(9, 2131624263, 2131624264, "GIFT");
        i25 i25Var11 = new i25(10, 2131624265, 2131624266, "LOCATION");
        F = i25Var11;
        i25 i25Var12 = new i25(11, 2131624277, 2131624278, "STICKER");
        G = i25Var12;
        i25 i25Var13 = new i25(12, 2131624257, 2131624258, "EMOJI");
        H = i25Var13;
        i25 i25Var14 = new i25(13, 2131624267, 2131624268, "MODELS");
        I = i25Var14;
        i25 i25Var15 = new i25(14, 2131624269, 2131624270, "MUSIC");
        J = i25Var15;
        i25 i25Var16 = new i25(15, 2131624272, 2131624273, "POLL");
        K = i25Var16;
        i25 i25Var17 = new i25(16, 2131624279, 2131624280, "SYMBOLS");
        L = i25Var17;
        i25 i25Var18 = new i25(17, 2131624274, 2131624275, "REPLIES");
        M = i25Var18;
        i25 i25Var19 = new i25(18, 2131624281, 2131624282, "WALLET");
        i25 i25Var20 = new i25();
        N = i25Var20;
        i25 i25Var21 = new i25(20, 2131624248, 2131624249, "ARTICLE");
        O = i25Var21;
        i25 i25Var22 = new i25(21, 2131624041, 2131624042, "GRAM");
        P = i25Var22;
        i25 i25Var23 = new i25(22, 2131623944, 25, 49, "BOOSTS");
        Q = i25Var23;
        i25 i25Var24 = new i25(23, 2131624091, 19, 45, "MONETIZATION");
        R = i25Var24;
        i25 i25Var25 = new i25(24, 2131624102, 20, 40, "STORIES_SAVED");
        S = i25Var25;
        i25 i25Var26 = new i25("STORIES_ARCHIVE", 25, 2131624101);
        T = i25Var26;
        U = new i25[]{i25Var, i25Var2, i25Var3, i25Var4, i25Var5, i25Var6, i25Var7, i25Var8, i25Var9, i25Var10, i25Var11, i25Var12, i25Var13, i25Var14, i25Var15, i25Var16, i25Var17, i25Var18, i25Var19, i25Var20, i25Var21, i25Var22, i25Var23, i25Var24, i25Var25, i25Var26};
    }

    public i25() {
        this.c = 2131232799;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static i25 valueOf(String str) {
        return (i25) Enum.valueOf(i25.class, str);
    }

    public static i25[] values() {
        return (i25[]) U.clone();
    }

    public i25(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public i25(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public i25(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
