package defpackage;
public final class m55 {
    public static final m55 E;
    public static final m55 F;
    public static final m55 G;
    public static final m55 H;
    public static final m55 I;
    public static final m55 J;
    public static final m55 K;
    public static final m55 L;
    public static final m55 M;
    public static final m55 N;
    public static final m55 O;
    public static final m55 P;
    public static final m55 Q;
    public static final m55 R;
    public static final m55 S;
    public static final m55 T;
    public static final m55[] U;
    public static final m55 f;
    public static final m55 h;
    public static final m55 n;
    public static final m55 r;
    public static final m55 s;
    public static final m55 w;
    public static final m55 x;
    public static final m55 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    m55 EF9;
    m55 EF1;

    static {
        m55 m55Var = new m55("CONTACTS", 0, 2131624257);
        f = m55Var;
        m55 m55Var2 = new m55("NEWS", 1, 2131624272);
        h = m55Var2;
        m55 m55Var3 = new m55("CALLS", 2, 2131624251);
        n = m55Var3;
        m55 m55Var4 = new m55("CHATS", 3, 2131624252);
        r = m55Var4;
        m55 m55Var5 = new m55("SETTINGS", 4, 2131624277);
        s = m55Var5;
        m55 m55Var6 = new m55(5, 2131624253, 2131624254, "CHECKLIST");
        w = m55Var6;
        m55 m55Var7 = new m55(6, 2131624255, 2131624256, "COLORS");
        x = m55Var7;
        m55 m55Var8 = new m55(7, 2131624260, 2131624261, "FILES");
        y = m55Var8;
        m55 m55Var9 = new m55(8, 2131624262, 2131624263, "GALLERY");
        E = m55Var9;
        m55 m55Var10 = new m55(9, 2131624264, 2131624265, "GIFT");
        m55 m55Var11 = new m55(10, 2131624266, 2131624267, "LOCATION");
        F = m55Var11;
        m55 m55Var12 = new m55(11, 2131624278, 2131624279, "STICKER");
        G = m55Var12;
        m55 m55Var13 = new m55(12, 2131624258, 2131624259, "EMOJI");
        H = m55Var13;
        m55 m55Var14 = new m55(13, 2131624268, 2131624269, "MODELS");
        I = m55Var14;
        m55 m55Var15 = new m55(14, 2131624270, 2131624271, "MUSIC");
        J = m55Var15;
        m55 m55Var16 = new m55(15, 2131624273, 2131624274, "POLL");
        K = m55Var16;
        m55 m55Var17 = new m55(16, 2131624280, 2131624281, "SYMBOLS");
        L = m55Var17;
        m55 m55Var18 = new m55(17, 2131624275, 2131624276, "REPLIES");
        M = m55Var18;
        m55 m55Var19 = new m55(18, 2131624282, 2131624283, "WALLET");
        m55 m55Var20 = new m55();
        N = m55Var20;
        m55 m55Var21 = new m55(20, 2131624249, 2131624250, "ARTICLE");
        O = m55Var21;
        m55 m55Var22 = new m55(21, 2131624042, 2131624043, "GRAM");
        P = m55Var22;
        m55 m55Var23 = new m55(22, 2131623944, 25, 49, "BOOSTS");
        Q = m55Var23;
        m55 m55Var24 = new m55(23, 2131624092, 19, 45, "MONETIZATION");
        R = m55Var24;
        m55 m55Var25 = new m55(24, 2131624103, 20, 40, "STORIES_SAVED");
        S = m55Var25;
        m55 m55Var26 = new m55("STORIES_ARCHIVE", 25, 2131624102);
        T = m55Var26;
        U = new m55[]{m55Var, m55Var2, m55Var3, m55Var4, m55Var5, m55Var6, m55Var7, m55Var8, m55Var9, m55Var10, m55Var11, m55Var12, m55Var13, m55Var14, m55Var15, m55Var16, m55Var17, m55Var18, m55Var19, m55Var20, m55Var21, m55Var22, m55Var23, m55Var24, m55Var25, m55Var26};
    }

    public m55() {
        this.c = 2131232806;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static m55 valueOf(String str) {
        return (m55) Enum.valueOf(m55.class, str);
    }

    public static m55[] values() {
        return (m55[]) U.clone();
    }

    public m55(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public m55(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public m55(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
