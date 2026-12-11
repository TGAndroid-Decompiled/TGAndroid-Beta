package defpackage;

import android.os.Bundle;
public final class i37 implements v37 {
    public final byte a;
    public final w37 b;

    public i37(w37 w37Var, qa9 qa9Var) {
        this.a = (byte) 1;
        this.b = w37Var;
    }

    @Override
    public final void a(d27 d27Var) {
        byte b = this.a;
        w37 w37Var = this.b;
        switch (b) {
            case 0:
                w37Var.j.m(d27Var);
                return;
            case 1:
                e37 e37Var = w37Var.j;
                e37Var.t();
                if (e37Var.t.S0() != null) {
                    psf psfVar = e37Var.e;
                    e37Var.q(d27Var);
                    psfVar.getClass();
                    jwe.c(new yha(-6));
                    return;
                }
                return;
            case 2:
                e37 e37Var2 = w37Var.j;
                e37Var2.t();
                e37Var2.t.S();
                return;
            case 3:
                e37 e37Var3 = w37Var.j;
                e37Var3.t();
                e37Var3.t.C();
                return;
            case 4:
                e37 e37Var4 = w37Var.j;
                e37Var4.t();
                e37Var4.t.L0();
                return;
            case 5:
                e37 e37Var5 = w37Var.j;
                e37Var5.t();
                e37Var5.t.K0();
                return;
            case 6:
                e37 e37Var6 = w37Var.j;
                e37Var6.getClass();
                pt5 c = jwe.c(Boolean.TRUE);
                a37 a37Var = new a37(e37Var6, d27Var, true);
                c.b(new gw4(c, a37Var, (byte) 0), new ng2(e37Var6, (byte) 3));
                return;
            case 7:
                e37 e37Var7 = w37Var.j;
                e37Var7.t();
                e37Var7.t.a();
                return;
            case 8:
                e37 e37Var8 = w37Var.j;
                e37Var8.t();
                e37Var8.t.stop();
                return;
            case 9:
                e37 e37Var9 = w37Var.j;
                e37Var9.t();
                fo8 fo8Var = e37Var9.t;
                if (nkc.d0(fo8Var, e37Var9.p)) {
                    nkc.L(fo8Var);
                    return;
                } else if (fo8Var != null && fo8Var.m0(1)) {
                    fo8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                e37 e37Var10 = w37Var.j;
                e37Var10.t();
                e37Var10.t.J0();
                return;
            case 11:
                e37 e37Var11 = w37Var.j;
                e37Var11.t();
                e37Var11.t.d0();
                return;
            default:
                e37 e37Var12 = w37Var.j;
                e37Var12.t();
                fo8 fo8Var2 = e37Var12.t;
                String str = nkc.a;
                if (fo8Var2 != null && fo8Var2.m0(1)) {
                    fo8Var2.b();
                    return;
                }
                return;
        }
    }

    public i37(w37 w37Var, byte b) {
        this.a = b;
        this.b = w37Var;
    }

    public i37(w37 w37Var, zga zgaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = w37Var;
    }
}
