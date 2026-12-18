package defpackage;
public final class ed2 {
    public static final ed2 H;
    public static final ed2 I;
    public static final ed2 J;
    public static final ed2 K;
    public static final ed2 L;
    public static final ed2 M;
    public static final ed2 N;
    public static final ed2 O;
    public static final ed2[] P;
    public static final ed2[] Q;
    public static final ed2 a;
    public static final ed2 b;
    public static final ed2 c;
    public static final ed2 d;
    public static final ed2 e;
    public static final ed2 f;
    public static final ed2 h;
    public static final ed2 n;
    public static final ed2 r;
    public static final ed2 s;
    public static final ed2 w;
    public static final ed2 x;
    public static final ed2 y;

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
        Q = new ed2[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r2, r4, r6, r8, r10, r12, r14, r02, r16, r22, r03, r17};
        P = values();
    }

    public static defpackage.ed2 a(defpackage.ug7 r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed2.a(ug7):ed2");
    }

    public static ed2 c(ug7 ug7Var) {
        ed2 ed2Var = ug7Var.U;
        if (ed2Var == b) {
            return a(ug7Var);
        }
        return ed2Var;
    }

    public static ed2 valueOf(String str) {
        return (ed2) Enum.valueOf(ed2.class, str);
    }

    public static ed2[] values() {
        return (ed2[]) Q.clone();
    }

    public final boolean b() {
        if (this != b && this != H && this != I && this != J && this != K && this != L && this != M && this != N && this != O) {
            return false;
        }
        return true;
    }
}
