package defpackage;
public final class o55 {
    public static final o55 E;
    public static final o55 F;
    public static final o55 G;
    public static final o55 H;
    public static final o55 I;
    public static final o55 J;
    public static final o55 K;
    public static final o55 L;
    public static final o55 M;
    public static final o55 N;
    public static final o55 O;
    public static final o55 P;
    public static final o55 Q;
    public static final o55 R;
    public static final o55 S;
    public static final o55 T;
    public static final o55[] U;
    public static final o55 f;
    public static final o55 h;
    public static final o55 n;
    public static final o55 r;
    public static final o55 s;
    public static final o55 w;
    public static final o55 x;
    public static final o55 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    o55 EF9;
    o55 EF1;

    static {
        o55 o55Var = new o55("CONTACTS", 0, 2131624257);
        f = o55Var;
        o55 o55Var2 = new o55("NEWS", 1, 2131624272);
        h = o55Var2;
        o55 o55Var3 = new o55("CALLS", 2, 2131624251);
        n = o55Var3;
        o55 o55Var4 = new o55("CHATS", 3, 2131624252);
        r = o55Var4;
        o55 o55Var5 = new o55("SETTINGS", 4, 2131624277);
        s = o55Var5;
        o55 o55Var6 = new o55(5, 2131624253, 2131624254, "CHECKLIST");
        w = o55Var6;
        o55 o55Var7 = new o55(6, 2131624255, 2131624256, "COLORS");
        x = o55Var7;
        o55 o55Var8 = new o55(7, 2131624260, 2131624261, "FILES");
        y = o55Var8;
        o55 o55Var9 = new o55(8, 2131624262, 2131624263, "GALLERY");
        E = o55Var9;
        o55 o55Var10 = new o55(9, 2131624264, 2131624265, "GIFT");
        o55 o55Var11 = new o55(10, 2131624266, 2131624267, "LOCATION");
        F = o55Var11;
        o55 o55Var12 = new o55(11, 2131624278, 2131624279, "STICKER");
        G = o55Var12;
        o55 o55Var13 = new o55(12, 2131624258, 2131624259, "EMOJI");
        H = o55Var13;
        o55 o55Var14 = new o55(13, 2131624268, 2131624269, "MODELS");
        I = o55Var14;
        o55 o55Var15 = new o55(14, 2131624270, 2131624271, "MUSIC");
        J = o55Var15;
        o55 o55Var16 = new o55(15, 2131624273, 2131624274, "POLL");
        K = o55Var16;
        o55 o55Var17 = new o55(16, 2131624280, 2131624281, "SYMBOLS");
        L = o55Var17;
        o55 o55Var18 = new o55(17, 2131624275, 2131624276, "REPLIES");
        M = o55Var18;
        o55 o55Var19 = new o55(18, 2131624282, 2131624283, "WALLET");
        o55 o55Var20 = new o55();
        N = o55Var20;
        o55 o55Var21 = new o55(20, 2131624249, 2131624250, "ARTICLE");
        O = o55Var21;
        o55 o55Var22 = new o55(21, 2131624042, 2131624043, "GRAM");
        P = o55Var22;
        o55 o55Var23 = new o55(22, 2131623944, 25, 49, "BOOSTS");
        Q = o55Var23;
        o55 o55Var24 = new o55(23, 2131624092, 19, 45, "MONETIZATION");
        R = o55Var24;
        o55 o55Var25 = new o55(24, 2131624103, 20, 40, "STORIES_SAVED");
        S = o55Var25;
        o55 o55Var26 = new o55("STORIES_ARCHIVE", 25, 2131624102);
        T = o55Var26;
        U = new o55[]{o55Var, o55Var2, o55Var3, o55Var4, o55Var5, o55Var6, o55Var7, o55Var8, o55Var9, o55Var10, o55Var11, o55Var12, o55Var13, o55Var14, o55Var15, o55Var16, o55Var17, o55Var18, o55Var19, o55Var20, o55Var21, o55Var22, o55Var23, o55Var24, o55Var25, o55Var26};
    }

    public o55() {
        this.c = 2131232806;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static o55 valueOf(String str) {
        return (o55) Enum.valueOf(o55.class, str);
    }

    public static o55[] values() {
        return (o55[]) U.clone();
    }

    public o55(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public o55(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public o55(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
