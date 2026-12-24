package defpackage;
public abstract class e8f {
    public static mq8 a(mq8 mq8Var, mq8 mq8Var2) {
        if (mq8Var != null) {
            go4 go4Var = mq8Var.a;
            if (mq8Var2 != null) {
                lq8 lq8Var = new lq8();
                for (int i = 0; i < go4Var.a.size(); i++) {
                    if (mq8Var2.a(go4Var.a(i))) {
                        lq8Var.a.b(go4Var.a(i));
                    }
                }
                return lq8Var.b();
            }
        }
        return mq8.b;
    }

    public static void b(qq8 qq8Var, h47 h47Var) {
        int i = h47Var.b;
        long j = h47Var.c;
        lv5 lv5Var = h47Var.a;
        if (i == -1) {
            if (qq8Var.m0(20)) {
                qq8Var.N0(lv5Var);
            } else if (!lv5Var.isEmpty()) {
                qq8Var.D0((p07) lv5Var.get(0));
            }
        } else if (qq8Var.m0(20)) {
            qq8Var.T(lv5Var, h47Var.b, j);
        } else if (!lv5Var.isEmpty()) {
            qq8Var.r((p07) lv5Var.get(0), j);
        }
    }
}
