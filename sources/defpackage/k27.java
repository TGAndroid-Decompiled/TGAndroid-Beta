package defpackage;

import android.os.Bundle;
public final class k27 implements x27 {
    public final byte a;
    public final y27 b;

    public k27(y27 y27Var, l99 l99Var) {
        this.a = (byte) 1;
        this.b = y27Var;
    }

    @Override
    public final void a(f17 f17Var) {
        byte b = this.a;
        y27 y27Var = this.b;
        switch (b) {
            case 0:
                y27Var.j.m(f17Var);
                return;
            case 1:
                g27 g27Var = y27Var.j;
                g27Var.t();
                if (g27Var.t.S0() != null) {
                    yrf yrfVar = g27Var.e;
                    g27Var.q(f17Var);
                    yrfVar.getClass();
                    tve.c(new aha(-6));
                    return;
                }
                return;
            case 2:
                g27 g27Var2 = y27Var.j;
                g27Var2.t();
                g27Var2.t.S();
                return;
            case 3:
                g27 g27Var3 = y27Var.j;
                g27Var3.t();
                g27Var3.t.C();
                return;
            case 4:
                g27 g27Var4 = y27Var.j;
                g27Var4.t();
                g27Var4.t.L0();
                return;
            case 5:
                g27 g27Var5 = y27Var.j;
                g27Var5.t();
                g27Var5.t.K0();
                return;
            case 6:
                g27 g27Var6 = y27Var.j;
                g27Var6.getClass();
                fs5 c = tve.c(Boolean.TRUE);
                c27 c27Var = new c27(g27Var6, f17Var, true);
                c.b(new yv4(c, c27Var, (byte) 0), new fg2(g27Var6, (byte) 3));
                return;
            case 7:
                g27 g27Var7 = y27Var.j;
                g27Var7.t();
                g27Var7.t.a();
                return;
            case 8:
                g27 g27Var8 = y27Var.j;
                g27Var8.t();
                g27Var8.t.stop();
                return;
            case 9:
                g27 g27Var9 = y27Var.j;
                g27Var9.t();
                bn8 bn8Var = g27Var9.t;
                if (wjc.d0(bn8Var, g27Var9.p)) {
                    wjc.L(bn8Var);
                    return;
                } else if (bn8Var != null && bn8Var.m0(1)) {
                    bn8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                g27 g27Var10 = y27Var.j;
                g27Var10.t();
                g27Var10.t.J0();
                return;
            case 11:
                g27 g27Var11 = y27Var.j;
                g27Var11.t();
                g27Var11.t.d0();
                return;
            default:
                g27 g27Var12 = y27Var.j;
                g27Var12.t();
                bn8 bn8Var2 = g27Var12.t;
                String str = wjc.a;
                if (bn8Var2 != null && bn8Var2.m0(1)) {
                    bn8Var2.b();
                    return;
                }
                return;
        }
    }

    public k27(y27 y27Var, byte b) {
        this.a = b;
        this.b = y27Var;
    }

    public k27(y27 y27Var, bga bgaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = y27Var;
    }
}
