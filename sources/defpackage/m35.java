package defpackage;
public final class m35 {
    public static final m35 E;
    public static final m35 F;
    public static final m35 G;
    public static final m35 H;
    public static final m35 I;
    public static final m35 J;
    public static final m35 K;
    public static final m35 L;
    public static final m35 M;
    public static final m35 N;
    public static final m35 O;
    public static final m35 P;
    public static final m35 Q;
    public static final m35 R;
    public static final m35 S;
    public static final m35 T;
    public static final m35[] U;
    public static final m35 f;
    public static final m35 h;
    public static final m35 n;
    public static final m35 r;
    public static final m35 s;
    public static final m35 w;
    public static final m35 x;
    public static final m35 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    m35 EF9;
    m35 EF1;

    static {
        m35 m35Var = new m35("CONTACTS", 0, 2131624256);
        f = m35Var;
        m35 m35Var2 = new m35("NEWS", 1, 2131624271);
        h = m35Var2;
        m35 m35Var3 = new m35("CALLS", 2, 2131624250);
        n = m35Var3;
        m35 m35Var4 = new m35("CHATS", 3, 2131624251);
        r = m35Var4;
        m35 m35Var5 = new m35("SETTINGS", 4, 2131624276);
        s = m35Var5;
        m35 m35Var6 = new m35(5, 2131624252, 2131624253, "CHECKLIST");
        w = m35Var6;
        m35 m35Var7 = new m35(6, 2131624254, 2131624255, "COLORS");
        x = m35Var7;
        m35 m35Var8 = new m35(7, 2131624259, 2131624260, "FILES");
        y = m35Var8;
        m35 m35Var9 = new m35(8, 2131624261, 2131624262, "GALLERY");
        E = m35Var9;
        m35 m35Var10 = new m35(9, 2131624263, 2131624264, "GIFT");
        m35 m35Var11 = new m35(10, 2131624265, 2131624266, "LOCATION");
        F = m35Var11;
        m35 m35Var12 = new m35(11, 2131624277, 2131624278, "STICKER");
        G = m35Var12;
        m35 m35Var13 = new m35(12, 2131624257, 2131624258, "EMOJI");
        H = m35Var13;
        m35 m35Var14 = new m35(13, 2131624267, 2131624268, "MODELS");
        I = m35Var14;
        m35 m35Var15 = new m35(14, 2131624269, 2131624270, "MUSIC");
        J = m35Var15;
        m35 m35Var16 = new m35(15, 2131624272, 2131624273, "POLL");
        K = m35Var16;
        m35 m35Var17 = new m35(16, 2131624279, 2131624280, "SYMBOLS");
        L = m35Var17;
        m35 m35Var18 = new m35(17, 2131624274, 2131624275, "REPLIES");
        M = m35Var18;
        m35 m35Var19 = new m35(18, 2131624281, 2131624282, "WALLET");
        m35 m35Var20 = new m35();
        N = m35Var20;
        m35 m35Var21 = new m35(20, 2131624248, 2131624249, "ARTICLE");
        O = m35Var21;
        m35 m35Var22 = new m35(21, 2131624041, 2131624042, "GRAM");
        P = m35Var22;
        m35 m35Var23 = new m35(22, 2131623944, 25, 49, "BOOSTS");
        Q = m35Var23;
        m35 m35Var24 = new m35(23, 2131624091, 19, 45, "MONETIZATION");
        R = m35Var24;
        m35 m35Var25 = new m35(24, 2131624102, 20, 40, "STORIES_SAVED");
        S = m35Var25;
        m35 m35Var26 = new m35("STORIES_ARCHIVE", 25, 2131624101);
        T = m35Var26;
        U = new m35[]{m35Var, m35Var2, m35Var3, m35Var4, m35Var5, m35Var6, m35Var7, m35Var8, m35Var9, m35Var10, m35Var11, m35Var12, m35Var13, m35Var14, m35Var15, m35Var16, m35Var17, m35Var18, m35Var19, m35Var20, m35Var21, m35Var22, m35Var23, m35Var24, m35Var25, m35Var26};
    }

    public m35() {
        this.c = 2131232803;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static m35 valueOf(String str) {
        return (m35) Enum.valueOf(m35.class, str);
    }

    public static m35[] values() {
        return (m35[]) U.clone();
    }

    public m35(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public m35(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public m35(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
