package defpackage;

import android.os.Bundle;
public final class q27 implements d37 {
    public final byte a;
    public final e37 b;

    public q27(e37 e37Var, u99 u99Var) {
        this.a = (byte) 1;
        this.b = e37Var;
    }

    @Override
    public final void a(l17 l17Var) {
        byte b = this.a;
        e37 e37Var = this.b;
        switch (b) {
            case 0:
                e37Var.j.m(l17Var);
                return;
            case 1:
                m27 m27Var = e37Var.j;
                m27Var.t();
                if (m27Var.t.S0() != null) {
                    esf esfVar = m27Var.e;
                    m27Var.q(l17Var);
                    esfVar.getClass();
                    yve.c(new lha(-6));
                    return;
                }
                return;
            case 2:
                m27 m27Var2 = e37Var.j;
                m27Var2.t();
                m27Var2.t.S();
                return;
            case 3:
                m27 m27Var3 = e37Var.j;
                m27Var3.t();
                m27Var3.t.C();
                return;
            case 4:
                m27 m27Var4 = e37Var.j;
                m27Var4.t();
                m27Var4.t.L0();
                return;
            case 5:
                m27 m27Var5 = e37Var.j;
                m27Var5.t();
                m27Var5.t.K0();
                return;
            case 6:
                m27 m27Var6 = e37Var.j;
                m27Var6.getClass();
                ms5 c = yve.c(Boolean.TRUE);
                i27 i27Var = new i27(m27Var6, l17Var, true);
                c.b(new dw4(c, i27Var, (byte) 0), new kg2(m27Var6, (byte) 3));
                return;
            case 7:
                m27 m27Var7 = e37Var.j;
                m27Var7.t();
                m27Var7.t.a();
                return;
            case 8:
                m27 m27Var8 = e37Var.j;
                m27Var8.t();
                m27Var8.t.stop();
                return;
            case 9:
                m27 m27Var9 = e37Var.j;
                m27Var9.t();
                in8 in8Var = m27Var9.t;
                if (dkc.d0(in8Var, m27Var9.p)) {
                    dkc.L(in8Var);
                    return;
                } else if (in8Var != null && in8Var.m0(1)) {
                    in8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                m27 m27Var10 = e37Var.j;
                m27Var10.t();
                m27Var10.t.J0();
                return;
            case 11:
                m27 m27Var11 = e37Var.j;
                m27Var11.t();
                m27Var11.t.d0();
                return;
            default:
                m27 m27Var12 = e37Var.j;
                m27Var12.t();
                in8 in8Var2 = m27Var12.t;
                String str = dkc.a;
                if (in8Var2 != null && in8Var2.m0(1)) {
                    in8Var2.b();
                    return;
                }
                return;
        }
    }

    public q27(e37 e37Var, byte b) {
        this.a = b;
        this.b = e37Var;
    }

    public q27(e37 e37Var, mga mgaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = e37Var;
    }
}
