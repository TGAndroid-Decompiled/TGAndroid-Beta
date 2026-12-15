package defpackage;
public final class r55 {
    public static final r55 E;
    public static final r55 F;
    public static final r55 G;
    public static final r55 H;
    public static final r55 I;
    public static final r55 J;
    public static final r55 K;
    public static final r55 L;
    public static final r55 M;
    public static final r55 N;
    public static final r55 O;
    public static final r55 P;
    public static final r55 Q;
    public static final r55 R;
    public static final r55 S;
    public static final r55 T;
    public static final r55[] U;
    public static final r55 f;
    public static final r55 h;
    public static final r55 n;
    public static final r55 r;
    public static final r55 s;
    public static final r55 w;
    public static final r55 x;
    public static final r55 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    r55 EF9;
    r55 EF1;

    static {
        r55 r55Var = new r55("CONTACTS", 0, 2131624257);
        f = r55Var;
        r55 r55Var2 = new r55("NEWS", 1, 2131624272);
        h = r55Var2;
        r55 r55Var3 = new r55("CALLS", 2, 2131624251);
        n = r55Var3;
        r55 r55Var4 = new r55("CHATS", 3, 2131624252);
        r = r55Var4;
        r55 r55Var5 = new r55("SETTINGS", 4, 2131624277);
        s = r55Var5;
        r55 r55Var6 = new r55(5, 2131624253, 2131624254, "CHECKLIST");
        w = r55Var6;
        r55 r55Var7 = new r55(6, 2131624255, 2131624256, "COLORS");
        x = r55Var7;
        r55 r55Var8 = new r55(7, 2131624260, 2131624261, "FILES");
        y = r55Var8;
        r55 r55Var9 = new r55(8, 2131624262, 2131624263, "GALLERY");
        E = r55Var9;
        r55 r55Var10 = new r55(9, 2131624264, 2131624265, "GIFT");
        r55 r55Var11 = new r55(10, 2131624266, 2131624267, "LOCATION");
        F = r55Var11;
        r55 r55Var12 = new r55(11, 2131624278, 2131624279, "STICKER");
        G = r55Var12;
        r55 r55Var13 = new r55(12, 2131624258, 2131624259, "EMOJI");
        H = r55Var13;
        r55 r55Var14 = new r55(13, 2131624268, 2131624269, "MODELS");
        I = r55Var14;
        r55 r55Var15 = new r55(14, 2131624270, 2131624271, "MUSIC");
        J = r55Var15;
        r55 r55Var16 = new r55(15, 2131624273, 2131624274, "POLL");
        K = r55Var16;
        r55 r55Var17 = new r55(16, 2131624280, 2131624281, "SYMBOLS");
        L = r55Var17;
        r55 r55Var18 = new r55(17, 2131624275, 2131624276, "REPLIES");
        M = r55Var18;
        r55 r55Var19 = new r55(18, 2131624282, 2131624283, "WALLET");
        r55 r55Var20 = new r55();
        N = r55Var20;
        r55 r55Var21 = new r55(20, 2131624249, 2131624250, "ARTICLE");
        O = r55Var21;
        r55 r55Var22 = new r55(21, 2131624042, 2131624043, "GRAM");
        P = r55Var22;
        r55 r55Var23 = new r55(22, 2131623944, 25, 49, "BOOSTS");
        Q = r55Var23;
        r55 r55Var24 = new r55(23, 2131624092, 19, 45, "MONETIZATION");
        R = r55Var24;
        r55 r55Var25 = new r55(24, 2131624103, 20, 40, "STORIES_SAVED");
        S = r55Var25;
        r55 r55Var26 = new r55("STORIES_ARCHIVE", 25, 2131624102);
        T = r55Var26;
        U = new r55[]{r55Var, r55Var2, r55Var3, r55Var4, r55Var5, r55Var6, r55Var7, r55Var8, r55Var9, r55Var10, r55Var11, r55Var12, r55Var13, r55Var14, r55Var15, r55Var16, r55Var17, r55Var18, r55Var19, r55Var20, r55Var21, r55Var22, r55Var23, r55Var24, r55Var25, r55Var26};
    }

    public r55() {
        this.c = 2131232806;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static r55 valueOf(String str) {
        return (r55) Enum.valueOf(r55.class, str);
    }

    public static r55[] values() {
        return (r55[]) U.clone();
    }

    public r55(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public r55(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public r55(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
