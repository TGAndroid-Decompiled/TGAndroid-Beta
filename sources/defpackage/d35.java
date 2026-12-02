package defpackage;
public final class d35 {
    public static final d35 E;
    public static final d35 F;
    public static final d35 G;
    public static final d35 H;
    public static final d35 I;
    public static final d35 J;
    public static final d35 K;
    public static final d35 L;
    public static final d35 M;
    public static final d35 N;
    public static final d35 O;
    public static final d35 P;
    public static final d35 Q;
    public static final d35 R;
    public static final d35 S;
    public static final d35 T;
    public static final d35[] U;
    public static final d35 f;
    public static final d35 h;
    public static final d35 n;
    public static final d35 r;
    public static final d35 s;
    public static final d35 w;
    public static final d35 x;
    public static final d35 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    d35 EF9;
    d35 EF1;

    static {
        d35 d35Var = new d35("CONTACTS", 0, 2131624256);
        f = d35Var;
        d35 d35Var2 = new d35("NEWS", 1, 2131624271);
        h = d35Var2;
        d35 d35Var3 = new d35("CALLS", 2, 2131624250);
        n = d35Var3;
        d35 d35Var4 = new d35("CHATS", 3, 2131624251);
        r = d35Var4;
        d35 d35Var5 = new d35("SETTINGS", 4, 2131624276);
        s = d35Var5;
        d35 d35Var6 = new d35(5, 2131624252, 2131624253, "CHECKLIST");
        w = d35Var6;
        d35 d35Var7 = new d35(6, 2131624254, 2131624255, "COLORS");
        x = d35Var7;
        d35 d35Var8 = new d35(7, 2131624259, 2131624260, "FILES");
        y = d35Var8;
        d35 d35Var9 = new d35(8, 2131624261, 2131624262, "GALLERY");
        E = d35Var9;
        d35 d35Var10 = new d35(9, 2131624263, 2131624264, "GIFT");
        d35 d35Var11 = new d35(10, 2131624265, 2131624266, "LOCATION");
        F = d35Var11;
        d35 d35Var12 = new d35(11, 2131624277, 2131624278, "STICKER");
        G = d35Var12;
        d35 d35Var13 = new d35(12, 2131624257, 2131624258, "EMOJI");
        H = d35Var13;
        d35 d35Var14 = new d35(13, 2131624267, 2131624268, "MODELS");
        I = d35Var14;
        d35 d35Var15 = new d35(14, 2131624269, 2131624270, "MUSIC");
        J = d35Var15;
        d35 d35Var16 = new d35(15, 2131624272, 2131624273, "POLL");
        K = d35Var16;
        d35 d35Var17 = new d35(16, 2131624279, 2131624280, "SYMBOLS");
        L = d35Var17;
        d35 d35Var18 = new d35(17, 2131624274, 2131624275, "REPLIES");
        M = d35Var18;
        d35 d35Var19 = new d35(18, 2131624281, 2131624282, "WALLET");
        d35 d35Var20 = new d35();
        N = d35Var20;
        d35 d35Var21 = new d35(20, 2131624248, 2131624249, "ARTICLE");
        O = d35Var21;
        d35 d35Var22 = new d35(21, 2131624041, 2131624042, "GRAM");
        P = d35Var22;
        d35 d35Var23 = new d35(22, 2131623944, 25, 49, "BOOSTS");
        Q = d35Var23;
        d35 d35Var24 = new d35(23, 2131624091, 19, 45, "MONETIZATION");
        R = d35Var24;
        d35 d35Var25 = new d35(24, 2131624102, 20, 40, "STORIES_SAVED");
        S = d35Var25;
        d35 d35Var26 = new d35("STORIES_ARCHIVE", 25, 2131624101);
        T = d35Var26;
        U = new d35[]{d35Var, d35Var2, d35Var3, d35Var4, d35Var5, d35Var6, d35Var7, d35Var8, d35Var9, d35Var10, d35Var11, d35Var12, d35Var13, d35Var14, d35Var15, d35Var16, d35Var17, d35Var18, d35Var19, d35Var20, d35Var21, d35Var22, d35Var23, d35Var24, d35Var25, d35Var26};
    }

    public d35() {
        this.c = 2131232799;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static d35 valueOf(String str) {
        return (d35) Enum.valueOf(d35.class, str);
    }

    public static d35[] values() {
        return (d35[]) U.clone();
    }

    public d35(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public d35(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public d35(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
