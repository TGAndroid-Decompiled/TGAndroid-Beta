package defpackage;
public final class s35 {
    public static final s35 E;
    public static final s35 F;
    public static final s35 G;
    public static final s35 H;
    public static final s35 I;
    public static final s35 J;
    public static final s35 K;
    public static final s35 L;
    public static final s35 M;
    public static final s35 N;
    public static final s35 O;
    public static final s35 P;
    public static final s35 Q;
    public static final s35 R;
    public static final s35 S;
    public static final s35 T;
    public static final s35[] U;
    public static final s35 f;
    public static final s35 h;
    public static final s35 n;
    public static final s35 r;
    public static final s35 s;
    public static final s35 w;
    public static final s35 x;
    public static final s35 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    s35 EF9;
    s35 EF1;

    static {
        s35 s35Var = new s35("CONTACTS", 0, 2131624257);
        f = s35Var;
        s35 s35Var2 = new s35("NEWS", 1, 2131624272);
        h = s35Var2;
        s35 s35Var3 = new s35("CALLS", 2, 2131624251);
        n = s35Var3;
        s35 s35Var4 = new s35("CHATS", 3, 2131624252);
        r = s35Var4;
        s35 s35Var5 = new s35("SETTINGS", 4, 2131624277);
        s = s35Var5;
        s35 s35Var6 = new s35(5, 2131624253, 2131624254, "CHECKLIST");
        w = s35Var6;
        s35 s35Var7 = new s35(6, 2131624255, 2131624256, "COLORS");
        x = s35Var7;
        s35 s35Var8 = new s35(7, 2131624260, 2131624261, "FILES");
        y = s35Var8;
        s35 s35Var9 = new s35(8, 2131624262, 2131624263, "GALLERY");
        E = s35Var9;
        s35 s35Var10 = new s35(9, 2131624264, 2131624265, "GIFT");
        s35 s35Var11 = new s35(10, 2131624266, 2131624267, "LOCATION");
        F = s35Var11;
        s35 s35Var12 = new s35(11, 2131624278, 2131624279, "STICKER");
        G = s35Var12;
        s35 s35Var13 = new s35(12, 2131624258, 2131624259, "EMOJI");
        H = s35Var13;
        s35 s35Var14 = new s35(13, 2131624268, 2131624269, "MODELS");
        I = s35Var14;
        s35 s35Var15 = new s35(14, 2131624270, 2131624271, "MUSIC");
        J = s35Var15;
        s35 s35Var16 = new s35(15, 2131624273, 2131624274, "POLL");
        K = s35Var16;
        s35 s35Var17 = new s35(16, 2131624280, 2131624281, "SYMBOLS");
        L = s35Var17;
        s35 s35Var18 = new s35(17, 2131624275, 2131624276, "REPLIES");
        M = s35Var18;
        s35 s35Var19 = new s35(18, 2131624282, 2131624283, "WALLET");
        s35 s35Var20 = new s35();
        N = s35Var20;
        s35 s35Var21 = new s35(20, 2131624249, 2131624250, "ARTICLE");
        O = s35Var21;
        s35 s35Var22 = new s35(21, 2131624042, 2131624043, "GRAM");
        P = s35Var22;
        s35 s35Var23 = new s35(22, 2131623944, 25, 49, "BOOSTS");
        Q = s35Var23;
        s35 s35Var24 = new s35(23, 2131624092, 19, 45, "MONETIZATION");
        R = s35Var24;
        s35 s35Var25 = new s35(24, 2131624103, 20, 40, "STORIES_SAVED");
        S = s35Var25;
        s35 s35Var26 = new s35("STORIES_ARCHIVE", 25, 2131624102);
        T = s35Var26;
        U = new s35[]{s35Var, s35Var2, s35Var3, s35Var4, s35Var5, s35Var6, s35Var7, s35Var8, s35Var9, s35Var10, s35Var11, s35Var12, s35Var13, s35Var14, s35Var15, s35Var16, s35Var17, s35Var18, s35Var19, s35Var20, s35Var21, s35Var22, s35Var23, s35Var24, s35Var25, s35Var26};
    }

    public s35() {
        this.c = 2131232803;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static s35 valueOf(String str) {
        return (s35) Enum.valueOf(s35.class, str);
    }

    public static s35[] values() {
        return (s35[]) U.clone();
    }

    public s35(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public s35(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public s35(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
