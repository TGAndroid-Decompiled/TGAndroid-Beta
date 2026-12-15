package defpackage;
public final class bc2 {
    public static final bc2 E;
    public static final bc2 F;
    public static final bc2 G;
    public static final bc2 H;
    public static final bc2 I;
    public static final bc2 J;
    public static final bc2 K;
    public static final bc2 L;
    public static final bc2[] M;
    public static final bc2[] N;
    public static final bc2 a;
    public static final bc2 b;
    public static final bc2 c;
    public static final bc2 d;
    public static final bc2 e;
    public static final bc2 f;
    public static final bc2 h;
    public static final bc2 n;
    public static final bc2 r;
    public static final bc2 s;
    public static final bc2 w;
    public static final bc2 x;
    public static final bc2 y;

    static {
        ?? r0 = new Enum("MESSAGE", 0);
        a = r0;
        ?? r1 = new Enum("ACTION", 1);
        b = r1;
        ?? r3 = new Enum("UNREAD", 2);
        c = r3;
        ?? r5 = new Enum("BOT_INFO", 3);
        d = r5;
        ?? r7 = new Enum("LOADING", 4);
        e = r7;
        ?? r9 = new Enum("SPACER", 5);
        f = r9;
        ?? r11 = new Enum("USER_INFO", 6);
        h = r11;
        ?? r13 = new Enum("USER_NAME_TIME", 7);
        n = r13;
        ?? r15 = new Enum("BOT_ASK", 8);
        r = r15;
        ?? r2 = new Enum("UNSUPPORTED", 9);
        s = r2;
        ?? r4 = new Enum("BACKGROUND_BUTTONS", 10);
        w = r4;
        ?? r6 = new Enum("MESSAGES_BUTTONS", 11);
        x = r6;
        ?? r8 = new Enum("HIDDEN", 12);
        y = r8;
        ?? r10 = new Enum("ACTION_GIFT", 13);
        E = r10;
        ?? r12 = new Enum("ACTION_OFFER", 14);
        F = r12;
        ?? r14 = new Enum("ACTION_NOTICE", 15);
        G = r14;
        ?? r02 = new Enum("ACTION_UNIQUE_GIFT", 16);
        H = r02;
        ?? r16 = new Enum("ACTION_WALLET", 17);
        I = r16;
        ?? r22 = new Enum("ACTION_BIRTHDAY", 18);
        J = r22;
        ?? r03 = new Enum("ACTION_PHOTO", 19);
        K = r03;
        ?? r17 = new Enum("ACTION_POST_APPROVAL", 20);
        L = r17;
        N = new bc2[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r2, r4, r6, r8, r10, r12, r14, r02, r16, r22, r03, r17};
        M = values();
    }

    public static defpackage.bc2 a(defpackage.db7 r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc2.a(db7):bc2");
    }

    public static bc2 c(db7 db7Var) {
        bc2 bc2Var = db7Var.U;
        if (bc2Var == b) {
            return a(db7Var);
        }
        return bc2Var;
    }

    public static bc2 valueOf(String str) {
        return (bc2) Enum.valueOf(bc2.class, str);
    }

    public static bc2[] values() {
        return (bc2[]) N.clone();
    }

    public final boolean b() {
        if (this != b && this != E && this != F && this != G && this != H && this != I && this != J && this != K && this != L) {
            return false;
        }
        return true;
    }
}
