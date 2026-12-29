package defpackage;

import android.os.Bundle;
public final class p57 implements c67 {
    public final byte a;
    public final d67 b;

    public p57(d67 d67Var, ad9 ad9Var) {
        this.a = (byte) 1;
        this.b = d67Var;
    }

    @Override
    public final void a(j47 j47Var) {
        byte b = this.a;
        d67 d67Var = this.b;
        switch (b) {
            case 0:
                d67Var.j.m(j47Var);
                return;
            case 1:
                l57 l57Var = d67Var.j;
                l57Var.t();
                if (l57Var.t.S0() != null) {
                    fm5 fm5Var = l57Var.e;
                    l57Var.q(j47Var);
                    fm5Var.getClass();
                    uph.c(new gka(-6));
                    return;
                }
                return;
            case 2:
                l57 l57Var2 = d67Var.j;
                l57Var2.t();
                l57Var2.t.S();
                return;
            case 3:
                l57 l57Var3 = d67Var.j;
                l57Var3.t();
                l57Var3.t.C();
                return;
            case 4:
                l57 l57Var4 = d67Var.j;
                l57Var4.t();
                l57Var4.t.L0();
                return;
            case 5:
                l57 l57Var5 = d67Var.j;
                l57Var5.t();
                l57Var5.t.K0();
                return;
            case 6:
                l57 l57Var6 = d67Var.j;
                l57Var6.getClass();
                uu5 c = uph.c(Boolean.TRUE);
                h57 h57Var = new h57(l57Var6, j47Var, true);
                c.b(new ay4(c, h57Var, (byte) 0), new jg2(l57Var6, (byte) 2));
                return;
            case 7:
                l57 l57Var7 = d67Var.j;
                l57Var7.t();
                l57Var7.t.a();
                return;
            case 8:
                l57 l57Var8 = d67Var.j;
                l57Var8.t();
                l57Var8.t.stop();
                return;
            case 9:
                l57 l57Var9 = d67Var.j;
                l57Var9.t();
                sq8 sq8Var = l57Var9.t;
                if (lbf.i0(sq8Var, l57Var9.p)) {
                    lbf.N(sq8Var);
                    return;
                } else if (sq8Var != null && sq8Var.m0(1)) {
                    sq8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                l57 l57Var10 = d67Var.j;
                l57Var10.t();
                l57Var10.t.J0();
                return;
            case 11:
                l57 l57Var11 = d67Var.j;
                l57Var11.t();
                l57Var11.t.d0();
                return;
            default:
                l57 l57Var12 = d67Var.j;
                l57Var12.t();
                sq8 sq8Var2 = l57Var12.t;
                String str = lbf.a;
                if (sq8Var2 != null && sq8Var2.m0(1)) {
                    sq8Var2.b();
                    return;
                }
                return;
        }
    }

    public p57(d67 d67Var, byte b) {
        this.a = b;
        this.b = d67Var;
    }

    public p57(d67 d67Var, hja hjaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = d67Var;
    }
}
