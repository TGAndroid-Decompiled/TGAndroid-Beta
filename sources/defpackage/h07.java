package defpackage;

import android.os.Bundle;
public final class h07 implements u07 {
    public final byte a;
    public final v07 b;

    public h07(v07 v07Var, g69 g69Var) {
        this.a = (byte) 1;
        this.b = v07Var;
    }

    @Override
    public final void a(cz6 cz6Var) {
        byte b = this.a;
        v07 v07Var = this.b;
        switch (b) {
            case 0:
                v07Var.j.m(cz6Var);
                return;
            case 1:
                d07 d07Var = v07Var.j;
                d07Var.t();
                if (d07Var.t.S0() != null) {
                    hof hofVar = d07Var.e;
                    d07Var.q(cz6Var);
                    hofVar.getClass();
                    zre.c(new zda(-6));
                    return;
                }
                return;
            case 2:
                d07 d07Var2 = v07Var.j;
                d07Var2.t();
                d07Var2.t.S();
                return;
            case 3:
                d07 d07Var3 = v07Var.j;
                d07Var3.t();
                d07Var3.t.C();
                return;
            case 4:
                d07 d07Var4 = v07Var.j;
                d07Var4.t();
                d07Var4.t.L0();
                return;
            case 5:
                d07 d07Var5 = v07Var.j;
                d07Var5.t();
                d07Var5.t.K0();
                return;
            case 6:
                d07 d07Var6 = v07Var.j;
                d07Var6.getClass();
                gq5 c = zre.c(Boolean.TRUE);
                zz6 zz6Var = new zz6(d07Var6, cz6Var, true);
                c.b(new zt4(c, zz6Var, (byte) 0), new ze2(d07Var6, (byte) 3));
                return;
            case 7:
                d07 d07Var7 = v07Var.j;
                d07Var7.t();
                d07Var7.t.a();
                return;
            case 8:
                d07 d07Var8 = v07Var.j;
                d07Var8.t();
                d07Var8.t.stop();
                return;
            case 9:
                d07 d07Var9 = v07Var.j;
                d07Var9.t();
                yj8 yj8Var = d07Var9.t;
                if (egc.d0(yj8Var, d07Var9.p)) {
                    egc.L(yj8Var);
                    return;
                } else if (yj8Var != null && yj8Var.m0(1)) {
                    yj8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                d07 d07Var10 = v07Var.j;
                d07Var10.t();
                d07Var10.t.J0();
                return;
            case 11:
                d07 d07Var11 = v07Var.j;
                d07Var11.t();
                d07Var11.t.d0();
                return;
            default:
                d07 d07Var12 = v07Var.j;
                d07Var12.t();
                yj8 yj8Var2 = d07Var12.t;
                String str = egc.a;
                if (yj8Var2 != null && yj8Var2.m0(1)) {
                    yj8Var2.b();
                    return;
                }
                return;
        }
    }

    public h07(v07 v07Var, byte b) {
        this.a = b;
        this.b = v07Var;
    }

    public h07(v07 v07Var, ada adaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = v07Var;
    }
}
