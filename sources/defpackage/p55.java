package defpackage;
public final class p55 {
    public static final p55 E;
    public static final p55 F;
    public static final p55 G;
    public static final p55 H;
    public static final p55 I;
    public static final p55 J;
    public static final p55 K;
    public static final p55 L;
    public static final p55 M;
    public static final p55 N;
    public static final p55 O;
    public static final p55 P;
    public static final p55 Q;
    public static final p55 R;
    public static final p55 S;
    public static final p55 T;
    public static final p55[] U;
    public static final p55 f;
    public static final p55 h;
    public static final p55 n;
    public static final p55 r;
    public static final p55 s;
    public static final p55 w;
    public static final p55 x;
    public static final p55 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    p55 EF9;
    p55 EF1;

    static {
        p55 p55Var = new p55("CONTACTS", 0, 2131624257);
        f = p55Var;
        p55 p55Var2 = new p55("NEWS", 1, 2131624272);
        h = p55Var2;
        p55 p55Var3 = new p55("CALLS", 2, 2131624251);
        n = p55Var3;
        p55 p55Var4 = new p55("CHATS", 3, 2131624252);
        r = p55Var4;
        p55 p55Var5 = new p55("SETTINGS", 4, 2131624277);
        s = p55Var5;
        p55 p55Var6 = new p55(5, 2131624253, 2131624254, "CHECKLIST");
        w = p55Var6;
        p55 p55Var7 = new p55(6, 2131624255, 2131624256, "COLORS");
        x = p55Var7;
        p55 p55Var8 = new p55(7, 2131624260, 2131624261, "FILES");
        y = p55Var8;
        p55 p55Var9 = new p55(8, 2131624262, 2131624263, "GALLERY");
        E = p55Var9;
        p55 p55Var10 = new p55(9, 2131624264, 2131624265, "GIFT");
        p55 p55Var11 = new p55(10, 2131624266, 2131624267, "LOCATION");
        F = p55Var11;
        p55 p55Var12 = new p55(11, 2131624278, 2131624279, "STICKER");
        G = p55Var12;
        p55 p55Var13 = new p55(12, 2131624258, 2131624259, "EMOJI");
        H = p55Var13;
        p55 p55Var14 = new p55(13, 2131624268, 2131624269, "MODELS");
        I = p55Var14;
        p55 p55Var15 = new p55(14, 2131624270, 2131624271, "MUSIC");
        J = p55Var15;
        p55 p55Var16 = new p55(15, 2131624273, 2131624274, "POLL");
        K = p55Var16;
        p55 p55Var17 = new p55(16, 2131624280, 2131624281, "SYMBOLS");
        L = p55Var17;
        p55 p55Var18 = new p55(17, 2131624275, 2131624276, "REPLIES");
        M = p55Var18;
        p55 p55Var19 = new p55(18, 2131624282, 2131624283, "WALLET");
        p55 p55Var20 = new p55();
        N = p55Var20;
        p55 p55Var21 = new p55(20, 2131624249, 2131624250, "ARTICLE");
        O = p55Var21;
        p55 p55Var22 = new p55(21, 2131624042, 2131624043, "GRAM");
        P = p55Var22;
        p55 p55Var23 = new p55(22, 2131623944, 25, 49, "BOOSTS");
        Q = p55Var23;
        p55 p55Var24 = new p55(23, 2131624092, 19, 45, "MONETIZATION");
        R = p55Var24;
        p55 p55Var25 = new p55(24, 2131624103, 20, 40, "STORIES_SAVED");
        S = p55Var25;
        p55 p55Var26 = new p55("STORIES_ARCHIVE", 25, 2131624102);
        T = p55Var26;
        U = new p55[]{p55Var, p55Var2, p55Var3, p55Var4, p55Var5, p55Var6, p55Var7, p55Var8, p55Var9, p55Var10, p55Var11, p55Var12, p55Var13, p55Var14, p55Var15, p55Var16, p55Var17, p55Var18, p55Var19, p55Var20, p55Var21, p55Var22, p55Var23, p55Var24, p55Var25, p55Var26};
    }

    public p55() {
        this.c = 2131232806;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static p55 valueOf(String str) {
        return (p55) Enum.valueOf(p55.class, str);
    }

    public static p55[] values() {
        return (p55[]) U.clone();
    }

    public p55(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public p55(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public p55(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
