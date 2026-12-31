package defpackage;

import android.os.Bundle;
public final class r17 implements f27 {
    public final byte a;
    public final g27 b;

    public r17(g27 g27Var, s79 s79Var) {
        this.a = (byte) 1;
        this.b = g27Var;
    }

    @Override
    public final void a(l07 l07Var) {
        byte b = this.a;
        g27 g27Var = this.b;
        switch (b) {
            case 0:
                g27Var.j.m(l07Var);
                return;
            case 1:
                n17 n17Var = g27Var.j;
                n17Var.t();
                if (n17Var.t.S0() != null) {
                    fk7 fk7Var = n17Var.e;
                    n17Var.q(l07Var);
                    fk7Var.getClass();
                    hyh.c(new yda(-6));
                    return;
                }
                return;
            case 2:
                n17 n17Var2 = g27Var.j;
                n17Var2.t();
                n17Var2.t.S();
                return;
            case 3:
                n17 n17Var3 = g27Var.j;
                n17Var3.t();
                n17Var3.t.C();
                return;
            case 4:
                n17 n17Var4 = g27Var.j;
                n17Var4.t();
                n17Var4.t.L0();
                return;
            case 5:
                n17 n17Var5 = g27Var.j;
                n17Var5.t();
                n17Var5.t.K0();
                return;
            case 6:
                n17 n17Var6 = g27Var.j;
                n17Var6.getClass();
                lr5 c = hyh.c(Boolean.TRUE);
                j17 j17Var = new j17(n17Var6, l07Var, true);
                c.b(new kv4(c, j17Var, (byte) 0), new xe2(n17Var6, (byte) 2));
                return;
            case 7:
                n17 n17Var7 = g27Var.j;
                n17Var7.t();
                n17Var7.t.a();
                return;
            case 8:
                n17 n17Var8 = g27Var.j;
                n17Var8.t();
                n17Var8.t.stop();
                return;
            case 9:
                n17 n17Var9 = g27Var.j;
                n17Var9.t();
                yl8 yl8Var = n17Var9.t;
                if (pjf.i0(yl8Var, n17Var9.p)) {
                    pjf.N(yl8Var);
                    return;
                } else if (yl8Var != null && yl8Var.m0(1)) {
                    yl8Var.e();
                    return;
                } else {
                    return;
                }
            case 10:
                n17 n17Var10 = g27Var.j;
                n17Var10.t();
                n17Var10.t.J0();
                return;
            case 11:
                n17 n17Var11 = g27Var.j;
                n17Var11.t();
                n17Var11.t.d0();
                return;
            default:
                n17 n17Var12 = g27Var.j;
                n17Var12.t();
                yl8 yl8Var2 = n17Var12.t;
                String str = pjf.a;
                if (yl8Var2 != null && yl8Var2.m0(1)) {
                    yl8Var2.e();
                    return;
                }
                return;
        }
    }

    public r17(g27 g27Var, byte b) {
        this.a = b;
        this.b = g27Var;
    }

    public r17(g27 g27Var, zca zcaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = g27Var;
    }
}
