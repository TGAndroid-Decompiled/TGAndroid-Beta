package defpackage;
public final class e35 {
    public static final e35 E;
    public static final e35 F;
    public static final e35 G;
    public static final e35 H;
    public static final e35 I;
    public static final e35 J;
    public static final e35 K;
    public static final e35 L;
    public static final e35 M;
    public static final e35 N;
    public static final e35 O;
    public static final e35 P;
    public static final e35 Q;
    public static final e35 R;
    public static final e35 S;
    public static final e35 T;
    public static final e35[] U;
    public static final e35 f;
    public static final e35 h;
    public static final e35 n;
    public static final e35 r;
    public static final e35 s;
    public static final e35 w;
    public static final e35 x;
    public static final e35 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    e35 EF9;
    e35 EF1;

    static {
        e35 e35Var = new e35("CONTACTS", 0, 2131624256);
        f = e35Var;
        e35 e35Var2 = new e35("NEWS", 1, 2131624271);
        h = e35Var2;
        e35 e35Var3 = new e35("CALLS", 2, 2131624250);
        n = e35Var3;
        e35 e35Var4 = new e35("CHATS", 3, 2131624251);
        r = e35Var4;
        e35 e35Var5 = new e35("SETTINGS", 4, 2131624276);
        s = e35Var5;
        e35 e35Var6 = new e35(5, 2131624252, 2131624253, "CHECKLIST");
        w = e35Var6;
        e35 e35Var7 = new e35(6, 2131624254, 2131624255, "COLORS");
        x = e35Var7;
        e35 e35Var8 = new e35(7, 2131624259, 2131624260, "FILES");
        y = e35Var8;
        e35 e35Var9 = new e35(8, 2131624261, 2131624262, "GALLERY");
        E = e35Var9;
        e35 e35Var10 = new e35(9, 2131624263, 2131624264, "GIFT");
        e35 e35Var11 = new e35(10, 2131624265, 2131624266, "LOCATION");
        F = e35Var11;
        e35 e35Var12 = new e35(11, 2131624277, 2131624278, "STICKER");
        G = e35Var12;
        e35 e35Var13 = new e35(12, 2131624257, 2131624258, "EMOJI");
        H = e35Var13;
        e35 e35Var14 = new e35(13, 2131624267, 2131624268, "MODELS");
        I = e35Var14;
        e35 e35Var15 = new e35(14, 2131624269, 2131624270, "MUSIC");
        J = e35Var15;
        e35 e35Var16 = new e35(15, 2131624272, 2131624273, "POLL");
        K = e35Var16;
        e35 e35Var17 = new e35(16, 2131624279, 2131624280, "SYMBOLS");
        L = e35Var17;
        e35 e35Var18 = new e35(17, 2131624274, 2131624275, "REPLIES");
        M = e35Var18;
        e35 e35Var19 = new e35(18, 2131624281, 2131624282, "WALLET");
        e35 e35Var20 = new e35();
        N = e35Var20;
        e35 e35Var21 = new e35(20, 2131624248, 2131624249, "ARTICLE");
        O = e35Var21;
        e35 e35Var22 = new e35(21, 2131624041, 2131624042, "GRAM");
        P = e35Var22;
        e35 e35Var23 = new e35(22, 2131623944, 25, 49, "BOOSTS");
        Q = e35Var23;
        e35 e35Var24 = new e35(23, 2131624091, 19, 45, "MONETIZATION");
        R = e35Var24;
        e35 e35Var25 = new e35(24, 2131624102, 20, 40, "STORIES_SAVED");
        S = e35Var25;
        e35 e35Var26 = new e35("STORIES_ARCHIVE", 25, 2131624101);
        T = e35Var26;
        U = new e35[]{e35Var, e35Var2, e35Var3, e35Var4, e35Var5, e35Var6, e35Var7, e35Var8, e35Var9, e35Var10, e35Var11, e35Var12, e35Var13, e35Var14, e35Var15, e35Var16, e35Var17, e35Var18, e35Var19, e35Var20, e35Var21, e35Var22, e35Var23, e35Var24, e35Var25, e35Var26};
    }

    public e35() {
        this.c = 2131232799;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static e35 valueOf(String str) {
        return (e35) Enum.valueOf(e35.class, str);
    }

    public static e35[] values() {
        return (e35[]) U.clone();
    }

    public e35(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public e35(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public e35(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
