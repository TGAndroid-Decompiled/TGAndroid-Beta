package defpackage;
public final class ea5 {
    public static final ea5 H;
    public static final ea5 I;
    public static final ea5 J;
    public static final ea5 K;
    public static final ea5 L;
    public static final ea5 M;
    public static final ea5 N;
    public static final ea5 O;
    public static final ea5 P;
    public static final ea5 Q;
    public static final ea5 R;
    public static final ea5 S;
    public static final ea5 T;
    public static final ea5 U;
    public static final ea5 V;
    public static final ea5 W;
    public static final ea5[] X;
    public static final ea5 f;
    public static final ea5 h;
    public static final ea5 n;
    public static final ea5 r;
    public static final ea5 s;
    public static final ea5 w;
    public static final ea5 x;
    public static final ea5 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    ea5 EF9;
    ea5 EF1;

    static {
        ea5 ea5Var = new ea5("CONTACTS", 0, 2131624270);
        f = ea5Var;
        ea5 ea5Var2 = new ea5("NEWS", 1, 2131624285);
        h = ea5Var2;
        ea5 ea5Var3 = new ea5("CALLS", 2, 2131624264);
        n = ea5Var3;
        ea5 ea5Var4 = new ea5("CHATS", 3, 2131624265);
        r = ea5Var4;
        ea5 ea5Var5 = new ea5("SETTINGS", 4, 2131624290);
        s = ea5Var5;
        ea5 ea5Var6 = new ea5(5, 2131624266, 2131624267, "CHECKLIST");
        w = ea5Var6;
        ea5 ea5Var7 = new ea5(6, 2131624268, 2131624269, "COLORS");
        x = ea5Var7;
        ea5 ea5Var8 = new ea5(7, 2131624273, 2131624274, "FILES");
        y = ea5Var8;
        ea5 ea5Var9 = new ea5(8, 2131624275, 2131624276, "GALLERY");
        H = ea5Var9;
        ea5 ea5Var10 = new ea5(9, 2131624277, 2131624278, "GIFT");
        ea5 ea5Var11 = new ea5(10, 2131624279, 2131624280, "LOCATION");
        I = ea5Var11;
        ea5 ea5Var12 = new ea5(11, 2131624291, 2131624292, "STICKER");
        J = ea5Var12;
        ea5 ea5Var13 = new ea5(12, 2131624271, 2131624272, "EMOJI");
        K = ea5Var13;
        ea5 ea5Var14 = new ea5(13, 2131624281, 2131624282, "MODELS");
        L = ea5Var14;
        ea5 ea5Var15 = new ea5(14, 2131624283, 2131624284, "MUSIC");
        M = ea5Var15;
        ea5 ea5Var16 = new ea5(15, 2131624286, 2131624287, "POLL");
        N = ea5Var16;
        ea5 ea5Var17 = new ea5(16, 2131624293, 2131624294, "SYMBOLS");
        O = ea5Var17;
        ea5 ea5Var18 = new ea5(17, 2131624288, 2131624289, "REPLIES");
        P = ea5Var18;
        ea5 ea5Var19 = new ea5(18, 2131624295, 2131624296, "WALLET");
        ea5 ea5Var20 = new ea5();
        Q = ea5Var20;
        ea5 ea5Var21 = new ea5(20, 2131624262, 2131624263, "ARTICLE");
        R = ea5Var21;
        ea5 ea5Var22 = new ea5(21, 2131624056, 2131624057, "GRAM");
        S = ea5Var22;
        ea5 ea5Var23 = new ea5(22, 2131623944, 25, 49, "BOOSTS");
        T = ea5Var23;
        ea5 ea5Var24 = new ea5(23, 2131624108, 19, 45, "MONETIZATION");
        U = ea5Var24;
        ea5 ea5Var25 = new ea5(24, 2131624119, 20, 40, "STORIES_SAVED");
        V = ea5Var25;
        ea5 ea5Var26 = new ea5("STORIES_ARCHIVE", 25, 2131624118);
        W = ea5Var26;
        X = new ea5[]{ea5Var, ea5Var2, ea5Var3, ea5Var4, ea5Var5, ea5Var6, ea5Var7, ea5Var8, ea5Var9, ea5Var10, ea5Var11, ea5Var12, ea5Var13, ea5Var14, ea5Var15, ea5Var16, ea5Var17, ea5Var18, ea5Var19, ea5Var20, ea5Var21, ea5Var22, ea5Var23, ea5Var24, ea5Var25, ea5Var26};
    }

    public ea5() {
        this.c = 2131232810;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static ea5 valueOf(String str) {
        return (ea5) Enum.valueOf(ea5.class, str);
    }

    public static ea5[] values() {
        return (ea5[]) X.clone();
    }

    public ea5(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public ea5(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public ea5(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
