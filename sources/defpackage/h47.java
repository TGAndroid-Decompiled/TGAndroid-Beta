package defpackage;

import android.os.Bundle;
public final class h47 implements t47 {
    public final byte a;
    public final u47 b;

    public h47(u47 u47Var, ub9 ub9Var) {
        this.a = (byte) 1;
        this.b = u47Var;
    }

    @Override
    public final void a(a37 a37Var) {
        byte b = this.a;
        u47 u47Var = this.b;
        switch (b) {
            case 0:
                u47Var.j.m(a37Var);
                return;
            case 1:
                d47 d47Var = u47Var.j;
                d47Var.t();
                if (d47Var.t.S0() != null) {
                    suf sufVar = d47Var.e;
                    d47Var.q(a37Var);
                    sufVar.getClass();
                    nye.c(new mja(-6));
                    return;
                }
                return;
            case 2:
                d47 d47Var2 = u47Var.j;
                d47Var2.t();
                d47Var2.t.S();
                return;
            case 3:
                d47 d47Var3 = u47Var.j;
                d47Var3.t();
                d47Var3.t.C();
                return;
            case 4:
                d47 d47Var4 = u47Var.j;
                d47Var4.t();
                d47Var4.t.L0();
                return;
            case 5:
                d47 d47Var5 = u47Var.j;
                d47Var5.t();
                d47Var5.t.K0();
                return;
            case 6:
                d47 d47Var6 = u47Var.j;
                d47Var6.getClass();
                mu5 c = nye.c(Boolean.TRUE);
                z37 z37Var = new z37(d47Var6, a37Var, true);
                c.b(new vw4(c, z37Var, (byte) 0), new wg2(d47Var6, (byte) 3));
                return;
            case 7:
                d47 d47Var7 = u47Var.j;
                d47Var7.t();
                d47Var7.t.a();
                return;
            case 8:
                d47 d47Var8 = u47Var.j;
                d47Var8.t();
                d47Var8.t.stop();
                return;
            case 9:
                d47 d47Var9 = u47Var.j;
                d47Var9.t();
                ip8 ip8Var = d47Var9.t;
                if (nmc.d0(ip8Var, d47Var9.p)) {
                    nmc.L(ip8Var);
                    return;
                } else if (ip8Var != null && ip8Var.m0(1)) {
                    ip8Var.f();
                    return;
                } else {
                    return;
                }
            case 10:
                d47 d47Var10 = u47Var.j;
                d47Var10.t();
                d47Var10.t.J0();
                return;
            case 11:
                d47 d47Var11 = u47Var.j;
                d47Var11.t();
                d47Var11.t.d0();
                return;
            default:
                d47 d47Var12 = u47Var.j;
                d47Var12.t();
                ip8 ip8Var2 = d47Var12.t;
                String str = nmc.a;
                if (ip8Var2 != null && ip8Var2.m0(1)) {
                    ip8Var2.f();
                    return;
                }
                return;
        }
    }

    public h47(u47 u47Var, byte b) {
        this.a = b;
        this.b = u47Var;
    }

    public h47(u47 u47Var, mia miaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = u47Var;
    }
}
