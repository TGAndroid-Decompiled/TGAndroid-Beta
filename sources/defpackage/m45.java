package defpackage;
public final class m45 {
    public static final m45 H;
    public static final m45 I;
    public static final m45 J;
    public static final m45 K;
    public static final m45 L;
    public static final m45 M;
    public static final m45 N;
    public static final m45 O;
    public static final m45 P;
    public static final m45 Q;
    public static final m45 R;
    public static final m45 S;
    public static final m45 T;
    public static final m45 U;
    public static final m45 V;
    public static final m45 W;
    public static final m45[] X;
    public static final m45 f;
    public static final m45 h;
    public static final m45 n;
    public static final m45 r;
    public static final m45 s;
    public static final m45 w;
    public static final m45 x;
    public static final m45 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    m45 EF9;
    m45 EF1;

    static {
        m45 m45Var = new m45("CONTACTS", 0, 2131624271);
        f = m45Var;
        m45 m45Var2 = new m45("NEWS", 1, 2131624286);
        h = m45Var2;
        m45 m45Var3 = new m45("CALLS", 2, 2131624265);
        n = m45Var3;
        m45 m45Var4 = new m45("CHATS", 3, 2131624266);
        r = m45Var4;
        m45 m45Var5 = new m45("SETTINGS", 4, 2131624291);
        s = m45Var5;
        m45 m45Var6 = new m45(5, 2131624267, 2131624268, "CHECKLIST");
        w = m45Var6;
        m45 m45Var7 = new m45(6, 2131624269, 2131624270, "COLORS");
        x = m45Var7;
        m45 m45Var8 = new m45(7, 2131624274, 2131624275, "FILES");
        y = m45Var8;
        m45 m45Var9 = new m45(8, 2131624276, 2131624277, "GALLERY");
        H = m45Var9;
        m45 m45Var10 = new m45(9, 2131624278, 2131624279, "GIFT");
        m45 m45Var11 = new m45(10, 2131624280, 2131624281, "LOCATION");
        I = m45Var11;
        m45 m45Var12 = new m45(11, 2131624292, 2131624293, "STICKER");
        J = m45Var12;
        m45 m45Var13 = new m45(12, 2131624272, 2131624273, "EMOJI");
        K = m45Var13;
        m45 m45Var14 = new m45(13, 2131624282, 2131624283, "MODELS");
        L = m45Var14;
        m45 m45Var15 = new m45(14, 2131624284, 2131624285, "MUSIC");
        M = m45Var15;
        m45 m45Var16 = new m45(15, 2131624287, 2131624288, "POLL");
        N = m45Var16;
        m45 m45Var17 = new m45(16, 2131624294, 2131624295, "SYMBOLS");
        O = m45Var17;
        m45 m45Var18 = new m45(17, 2131624289, 2131624290, "REPLIES");
        P = m45Var18;
        m45 m45Var19 = new m45(18, 2131624296, 2131624297, "WALLET");
        m45 m45Var20 = new m45();
        Q = m45Var20;
        m45 m45Var21 = new m45(20, 2131624263, 2131624264, "ARTICLE");
        R = m45Var21;
        m45 m45Var22 = new m45(21, 2131624057, 2131624058, "GRAM");
        S = m45Var22;
        m45 m45Var23 = new m45(22, 2131623944, 25, 49, "BOOSTS");
        T = m45Var23;
        m45 m45Var24 = new m45(23, 2131624109, 19, 45, "MONETIZATION");
        U = m45Var24;
        m45 m45Var25 = new m45(24, 2131624120, 20, 40, "STORIES_SAVED");
        V = m45Var25;
        m45 m45Var26 = new m45("STORIES_ARCHIVE", 25, 2131624119);
        W = m45Var26;
        X = new m45[]{m45Var, m45Var2, m45Var3, m45Var4, m45Var5, m45Var6, m45Var7, m45Var8, m45Var9, m45Var10, m45Var11, m45Var12, m45Var13, m45Var14, m45Var15, m45Var16, m45Var17, m45Var18, m45Var19, m45Var20, m45Var21, m45Var22, m45Var23, m45Var24, m45Var25, m45Var26};
    }

    public m45() {
        this.c = 2131232811;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static m45 valueOf(String str) {
        return (m45) Enum.valueOf(m45.class, str);
    }

    public static m45[] values() {
        return (m45[]) X.clone();
    }

    public m45(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public m45(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public m45(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
