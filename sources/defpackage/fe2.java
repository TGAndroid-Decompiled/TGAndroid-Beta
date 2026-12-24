package defpackage;
public final class fe2 {
    public static final fe2 H;
    public static final fe2 I;
    public static final fe2 J;
    public static final fe2 K;
    public static final fe2 L;
    public static final fe2 M;
    public static final fe2 N;
    public static final fe2 O;
    public static final fe2[] P;
    public static final fe2[] Q;
    public static final fe2 a;
    public static final fe2 b;
    public static final fe2 c;
    public static final fe2 d;
    public static final fe2 e;
    public static final fe2 f;
    public static final fe2 h;
    public static final fe2 n;
    public static final fe2 r;
    public static final fe2 s;
    public static final fe2 w;
    public static final fe2 x;
    public static final fe2 y;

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
        H = r10;
        ?? r12 = new Enum("ACTION_OFFER", 14);
        I = r12;
        ?? r14 = new Enum("ACTION_NOTICE", 15);
        J = r14;
        ?? r02 = new Enum("ACTION_UNIQUE_GIFT", 16);
        K = r02;
        ?? r16 = new Enum("ACTION_WALLET", 17);
        L = r16;
        ?? r22 = new Enum("ACTION_BIRTHDAY", 18);
        M = r22;
        ?? r03 = new Enum("ACTION_PHOTO", 19);
        N = r03;
        ?? r17 = new Enum("ACTION_POST_APPROVAL", 20);
        O = r17;
        Q = new fe2[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r2, r4, r6, r8, r10, r12, r14, r02, r16, r22, r03, r17};
        P = values();
    }

    public static defpackage.fe2 a(defpackage.fi7 r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe2.a(fi7):fe2");
    }

    public static fe2 c(fi7 fi7Var) {
        fe2 fe2Var = fi7Var.U;
        if (fe2Var == b) {
            return a(fi7Var);
        }
        return fe2Var;
    }

    public static fe2 valueOf(String str) {
        return (fe2) Enum.valueOf(fe2.class, str);
    }

    public static fe2[] values() {
        return (fe2[]) Q.clone();
    }

    public final boolean b() {
        if (this != b && this != H && this != I && this != J && this != K && this != L && this != M && this != N && this != O) {
            return false;
        }
        return true;
    }
}
