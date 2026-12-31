package defpackage;
public final class na2 {
    public static final na2 H;
    public static final na2 I;
    public static final na2 J;
    public static final na2 K;
    public static final na2 L;
    public static final na2 M;
    public static final na2 N;
    public static final na2 O;
    public static final na2[] P;
    public static final na2[] Q;
    public static final na2 a;
    public static final na2 b;
    public static final na2 c;
    public static final na2 d;
    public static final na2 e;
    public static final na2 f;
    public static final na2 h;
    public static final na2 n;
    public static final na2 r;
    public static final na2 s;
    public static final na2 w;
    public static final na2 x;
    public static final na2 y;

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
        Q = new na2[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r2, r4, r6, r8, r10, r12, r14, r02, r16, r22, r03, r17};
        P = values();
    }

    public static defpackage.na2 a(defpackage.z77 r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na2.a(z77):na2");
    }

    public static na2 c(z77 z77Var) {
        na2 na2Var = z77Var.U;
        if (na2Var == b) {
            return a(z77Var);
        }
        return na2Var;
    }

    public static na2 valueOf(String str) {
        return (na2) Enum.valueOf(na2.class, str);
    }

    public static na2[] values() {
        return (na2[]) Q.clone();
    }

    public final boolean b() {
        if (this != b && this != H && this != I && this != J && this != K && this != L && this != M && this != N && this != O) {
            return false;
        }
        return true;
    }
}
