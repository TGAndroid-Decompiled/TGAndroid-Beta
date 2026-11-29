package defpackage;
public final class m15 {
    public static final m15 E;
    public static final m15 F;
    public static final m15 G;
    public static final m15 H;
    public static final m15 I;
    public static final m15 J;
    public static final m15 K;
    public static final m15 L;
    public static final m15 M;
    public static final m15 N;
    public static final m15 O;
    public static final m15 P;
    public static final m15 Q;
    public static final m15 R;
    public static final m15 S;
    public static final m15 T;
    public static final m15[] U;
    public static final m15 f;
    public static final m15 h;
    public static final m15 n;
    public static final m15 r;
    public static final m15 s;
    public static final m15 w;
    public static final m15 x;
    public static final m15 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    m15 EF9;
    m15 EF1;

    static {
        m15 m15Var = new m15("CONTACTS", 0, 2131624254);
        f = m15Var;
        m15 m15Var2 = new m15("NEWS", 1, 2131624269);
        h = m15Var2;
        m15 m15Var3 = new m15("CALLS", 2, 2131624248);
        n = m15Var3;
        m15 m15Var4 = new m15("CHATS", 3, 2131624249);
        r = m15Var4;
        m15 m15Var5 = new m15("SETTINGS", 4, 2131624274);
        s = m15Var5;
        m15 m15Var6 = new m15(5, 2131624250, 2131624251, "CHECKLIST");
        w = m15Var6;
        m15 m15Var7 = new m15(6, 2131624252, 2131624253, "COLORS");
        x = m15Var7;
        m15 m15Var8 = new m15(7, 2131624257, 2131624258, "FILES");
        y = m15Var8;
        m15 m15Var9 = new m15(8, 2131624259, 2131624260, "GALLERY");
        E = m15Var9;
        m15 m15Var10 = new m15(9, 2131624261, 2131624262, "GIFT");
        m15 m15Var11 = new m15(10, 2131624263, 2131624264, "LOCATION");
        F = m15Var11;
        m15 m15Var12 = new m15(11, 2131624275, 2131624276, "STICKER");
        G = m15Var12;
        m15 m15Var13 = new m15(12, 2131624255, 2131624256, "EMOJI");
        H = m15Var13;
        m15 m15Var14 = new m15(13, 2131624265, 2131624266, "MODELS");
        I = m15Var14;
        m15 m15Var15 = new m15(14, 2131624267, 2131624268, "MUSIC");
        J = m15Var15;
        m15 m15Var16 = new m15(15, 2131624270, 2131624271, "POLL");
        K = m15Var16;
        m15 m15Var17 = new m15(16, 2131624277, 2131624278, "SYMBOLS");
        L = m15Var17;
        m15 m15Var18 = new m15(17, 2131624272, 2131624273, "REPLIES");
        M = m15Var18;
        m15 m15Var19 = new m15(18, 2131624279, 2131624280, "WALLET");
        m15 m15Var20 = new m15();
        N = m15Var20;
        m15 m15Var21 = new m15(20, 2131624246, 2131624247, "ARTICLE");
        O = m15Var21;
        m15 m15Var22 = new m15(21, 2131624041, 2131624042, "GRAM");
        P = m15Var22;
        m15 m15Var23 = new m15(22, 2131623944, 25, 49, "BOOSTS");
        Q = m15Var23;
        m15 m15Var24 = new m15(23, 2131624091, 19, 45, "MONETIZATION");
        R = m15Var24;
        m15 m15Var25 = new m15(24, 2131624102, 20, 40, "STORIES_SAVED");
        S = m15Var25;
        m15 m15Var26 = new m15("STORIES_ARCHIVE", 25, 2131624101);
        T = m15Var26;
        U = new m15[]{m15Var, m15Var2, m15Var3, m15Var4, m15Var5, m15Var6, m15Var7, m15Var8, m15Var9, m15Var10, m15Var11, m15Var12, m15Var13, m15Var14, m15Var15, m15Var16, m15Var17, m15Var18, m15Var19, m15Var20, m15Var21, m15Var22, m15Var23, m15Var24, m15Var25, m15Var26};
    }

    public m15() {
        this.c = 2131232796;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static m15 valueOf(String str) {
        return (m15) Enum.valueOf(m15.class, str);
    }

    public static m15[] values() {
        return (m15[]) U.clone();
    }

    public m15(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public m15(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public m15(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
