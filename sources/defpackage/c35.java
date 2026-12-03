package defpackage;
public final class c35 {
    public static final c35 E;
    public static final c35 F;
    public static final c35 G;
    public static final c35 H;
    public static final c35 I;
    public static final c35 J;
    public static final c35 K;
    public static final c35 L;
    public static final c35 M;
    public static final c35 N;
    public static final c35 O;
    public static final c35 P;
    public static final c35 Q;
    public static final c35 R;
    public static final c35 S;
    public static final c35 T;
    public static final c35[] U;
    public static final c35 f;
    public static final c35 h;
    public static final c35 n;
    public static final c35 r;
    public static final c35 s;
    public static final c35 w;
    public static final c35 x;
    public static final c35 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    c35 EF9;
    c35 EF1;

    static {
        c35 c35Var = new c35("CONTACTS", 0, 2131624256);
        f = c35Var;
        c35 c35Var2 = new c35("NEWS", 1, 2131624271);
        h = c35Var2;
        c35 c35Var3 = new c35("CALLS", 2, 2131624250);
        n = c35Var3;
        c35 c35Var4 = new c35("CHATS", 3, 2131624251);
        r = c35Var4;
        c35 c35Var5 = new c35("SETTINGS", 4, 2131624276);
        s = c35Var5;
        c35 c35Var6 = new c35(5, 2131624252, 2131624253, "CHECKLIST");
        w = c35Var6;
        c35 c35Var7 = new c35(6, 2131624254, 2131624255, "COLORS");
        x = c35Var7;
        c35 c35Var8 = new c35(7, 2131624259, 2131624260, "FILES");
        y = c35Var8;
        c35 c35Var9 = new c35(8, 2131624261, 2131624262, "GALLERY");
        E = c35Var9;
        c35 c35Var10 = new c35(9, 2131624263, 2131624264, "GIFT");
        c35 c35Var11 = new c35(10, 2131624265, 2131624266, "LOCATION");
        F = c35Var11;
        c35 c35Var12 = new c35(11, 2131624277, 2131624278, "STICKER");
        G = c35Var12;
        c35 c35Var13 = new c35(12, 2131624257, 2131624258, "EMOJI");
        H = c35Var13;
        c35 c35Var14 = new c35(13, 2131624267, 2131624268, "MODELS");
        I = c35Var14;
        c35 c35Var15 = new c35(14, 2131624269, 2131624270, "MUSIC");
        J = c35Var15;
        c35 c35Var16 = new c35(15, 2131624272, 2131624273, "POLL");
        K = c35Var16;
        c35 c35Var17 = new c35(16, 2131624279, 2131624280, "SYMBOLS");
        L = c35Var17;
        c35 c35Var18 = new c35(17, 2131624274, 2131624275, "REPLIES");
        M = c35Var18;
        c35 c35Var19 = new c35(18, 2131624281, 2131624282, "WALLET");
        c35 c35Var20 = new c35();
        N = c35Var20;
        c35 c35Var21 = new c35(20, 2131624248, 2131624249, "ARTICLE");
        O = c35Var21;
        c35 c35Var22 = new c35(21, 2131624041, 2131624042, "GRAM");
        P = c35Var22;
        c35 c35Var23 = new c35(22, 2131623944, 25, 49, "BOOSTS");
        Q = c35Var23;
        c35 c35Var24 = new c35(23, 2131624091, 19, 45, "MONETIZATION");
        R = c35Var24;
        c35 c35Var25 = new c35(24, 2131624102, 20, 40, "STORIES_SAVED");
        S = c35Var25;
        c35 c35Var26 = new c35("STORIES_ARCHIVE", 25, 2131624101);
        T = c35Var26;
        U = new c35[]{c35Var, c35Var2, c35Var3, c35Var4, c35Var5, c35Var6, c35Var7, c35Var8, c35Var9, c35Var10, c35Var11, c35Var12, c35Var13, c35Var14, c35Var15, c35Var16, c35Var17, c35Var18, c35Var19, c35Var20, c35Var21, c35Var22, c35Var23, c35Var24, c35Var25, c35Var26};
    }

    public c35() {
        this.c = 2131232799;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static c35 valueOf(String str) {
        return (c35) Enum.valueOf(c35.class, str);
    }

    public static c35[] values() {
        return (c35[]) U.clone();
    }

    public c35(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public c35(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public c35(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
