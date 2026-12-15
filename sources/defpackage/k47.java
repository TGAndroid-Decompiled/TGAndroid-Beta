package defpackage;

import android.os.Bundle;
public final class k47 implements w47 {
    public final byte a;
    public final x47 b;

    public k47(x47 x47Var, xb9 xb9Var) {
        this.a = (byte) 1;
        this.b = x47Var;
    }

    @Override
    public final void a(d37 d37Var) {
        byte b = this.a;
        x47 x47Var = this.b;
        switch (b) {
            case 0:
                x47Var.j.m(d37Var);
                return;
            case 1:
                g47 g47Var = x47Var.j;
                g47Var.t();
                if (g47Var.t.S0() != null) {
                    wuf wufVar = g47Var.e;
                    g47Var.q(d37Var);
                    wufVar.getClass();
                    rye.c(new pja(-6));
                    return;
                }
                return;
            case 2:
                g47 g47Var2 = x47Var.j;
                g47Var2.t();
                g47Var2.t.S();
                return;
            case 3:
                g47 g47Var3 = x47Var.j;
                g47Var3.t();
                g47Var3.t.C();
                return;
            case 4:
                g47 g47Var4 = x47Var.j;
                g47Var4.t();
                g47Var4.t.L0();
                return;
            case 5:
                g47 g47Var5 = x47Var.j;
                g47Var5.t();
                g47Var5.t.K0();
                return;
            case 6:
                g47 g47Var6 = x47Var.j;
                g47Var6.getClass();
                pu5 c = rye.c(Boolean.TRUE);
                c47 c47Var = new c47(g47Var6, d37Var, true);
                c.b(new yw4(c, c47Var, (byte) 0), new wg2(g47Var6, (byte) 3));
                return;
            case 7:
                g47 g47Var7 = x47Var.j;
                g47Var7.t();
                g47Var7.t.a();
                return;
            case 8:
                g47 g47Var8 = x47Var.j;
                g47Var8.t();
                g47Var8.t.stop();
                return;
            case 9:
                g47 g47Var9 = x47Var.j;
                g47Var9.t();
                lp8 lp8Var = g47Var9.t;
                if (smc.d0(lp8Var, g47Var9.p)) {
                    smc.L(lp8Var);
                    return;
                } else if (lp8Var != null && lp8Var.m0(1)) {
                    lp8Var.f();
                    return;
                } else {
                    return;
                }
            case 10:
                g47 g47Var10 = x47Var.j;
                g47Var10.t();
                g47Var10.t.J0();
                return;
            case 11:
                g47 g47Var11 = x47Var.j;
                g47Var11.t();
                g47Var11.t.d0();
                return;
            default:
                g47 g47Var12 = x47Var.j;
                g47Var12.t();
                lp8 lp8Var2 = g47Var12.t;
                String str = smc.a;
                if (lp8Var2 != null && lp8Var2.m0(1)) {
                    lp8Var2.f();
                    return;
                }
                return;
        }
    }

    public k47(x47 x47Var, byte b) {
        this.a = b;
        this.b = x47Var;
    }

    public k47(x47 x47Var, pia piaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = x47Var;
    }
}
