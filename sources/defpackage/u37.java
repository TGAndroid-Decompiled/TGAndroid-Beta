package defpackage;

import android.os.Bundle;
public final class u37 implements h47 {
    public final byte a;
    public final i47 b;

    public u37(i47 i47Var, za9 za9Var) {
        this.a = (byte) 1;
        this.b = i47Var;
    }

    @Override
    public final void a(p27 p27Var) {
        byte b = this.a;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                i47Var.j.m(p27Var);
                return;
            case 1:
                q37 q37Var = i47Var.j;
                q37Var.t();
                if (q37Var.t.S0() != null) {
                    xsf xsfVar = q37Var.e;
                    q37Var.q(p27Var);
                    xsfVar.getClass();
                    rwe.c(new gia(-6));
                    return;
                }
                return;
            case 2:
                q37 q37Var2 = i47Var.j;
                q37Var2.t();
                q37Var2.t.S();
                return;
            case 3:
                q37 q37Var3 = i47Var.j;
                q37Var3.t();
                q37Var3.t.C();
                return;
            case 4:
                q37 q37Var4 = i47Var.j;
                q37Var4.t();
                q37Var4.t.L0();
                return;
            case 5:
                q37 q37Var5 = i47Var.j;
                q37Var5.t();
                q37Var5.t.K0();
                return;
            case 6:
                q37 q37Var6 = i47Var.j;
                q37Var6.getClass();
                qt5 c = rwe.c(Boolean.TRUE);
                m37 m37Var = new m37(q37Var6, p27Var, true);
                c.b(new iw4(c, m37Var, (byte) 0), new og2(q37Var6, (byte) 3));
                return;
            case 7:
                q37 q37Var7 = i47Var.j;
                q37Var7.t();
                q37Var7.t.a();
                return;
            case 8:
                q37 q37Var8 = i47Var.j;
                q37Var8.t();
                q37Var8.t.stop();
                return;
            case 9:
                q37 q37Var9 = i47Var.j;
                q37Var9.t();
                po8 po8Var = q37Var9.t;
                if (wkc.d0(po8Var, q37Var9.p)) {
                    wkc.L(po8Var);
                    return;
                } else if (po8Var != null && po8Var.m0(1)) {
                    po8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                q37 q37Var10 = i47Var.j;
                q37Var10.t();
                q37Var10.t.J0();
                return;
            case 11:
                q37 q37Var11 = i47Var.j;
                q37Var11.t();
                q37Var11.t.d0();
                return;
            default:
                q37 q37Var12 = i47Var.j;
                q37Var12.t();
                po8 po8Var2 = q37Var12.t;
                String str = wkc.a;
                if (po8Var2 != null && po8Var2.m0(1)) {
                    po8Var2.b();
                    return;
                }
                return;
        }
    }

    public u37(i47 i47Var, byte b) {
        this.a = b;
        this.b = i47Var;
    }

    public u37(i47 i47Var, hha hhaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = i47Var;
    }
}
