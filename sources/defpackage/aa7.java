package defpackage;

import android.os.Bundle;
public final class aa7 implements ma7 {
    public final byte a;
    public final na7 b;

    public aa7(na7 na7Var, ti9 ti9Var) {
        this.a = (byte) 1;
        this.b = na7Var;
    }

    @Override
    public final void a(v87 v87Var) {
        byte b = this.a;
        na7 na7Var = this.b;
        switch (b) {
            case 0:
                na7Var.j.m(v87Var);
                return;
            case 1:
                w97 w97Var = na7Var.j;
                w97Var.t();
                if (w97Var.t.S0() != null) {
                    e4g e4gVar = w97Var.e;
                    w97Var.q(v87Var);
                    e4gVar.getClass();
                    l9f.c(new lra(-6));
                    return;
                }
                return;
            case 2:
                w97 w97Var2 = na7Var.j;
                w97Var2.t();
                w97Var2.t.S();
                return;
            case 3:
                w97 w97Var3 = na7Var.j;
                w97Var3.t();
                w97Var3.t.C();
                return;
            case 4:
                w97 w97Var4 = na7Var.j;
                w97Var4.t();
                w97Var4.t.L0();
                return;
            case 5:
                w97 w97Var5 = na7Var.j;
                w97Var5.t();
                w97Var5.t.K0();
                return;
            case 6:
                w97 w97Var6 = na7Var.j;
                w97Var6.getClass();
                jz5 c = l9f.c(Boolean.TRUE);
                s97 s97Var = new s97(w97Var6, v87Var, true);
                c.b(new a15(c, s97Var, (byte) 0), new zh2(w97Var6, (byte) 2));
                return;
            case 7:
                w97 w97Var7 = na7Var.j;
                w97Var7.t();
                w97Var7.t.d();
                return;
            case 8:
                w97 w97Var8 = na7Var.j;
                w97Var8.t();
                w97Var8.t.stop();
                return;
            case 9:
                w97 w97Var9 = na7Var.j;
                w97Var9.t();
                cw8 cw8Var = w97Var9.t;
                if (ovc.i0(cw8Var, w97Var9.p)) {
                    ovc.N(cw8Var);
                    return;
                } else if (cw8Var != null && cw8Var.m0(1)) {
                    cw8Var.a();
                    return;
                } else {
                    return;
                }
            case 10:
                w97 w97Var10 = na7Var.j;
                w97Var10.t();
                w97Var10.t.J0();
                return;
            case 11:
                w97 w97Var11 = na7Var.j;
                w97Var11.t();
                w97Var11.t.d0();
                return;
            default:
                w97 w97Var12 = na7Var.j;
                w97Var12.t();
                cw8 cw8Var2 = w97Var12.t;
                String str = ovc.a;
                if (cw8Var2 != null && cw8Var2.m0(1)) {
                    cw8Var2.a();
                    return;
                }
                return;
        }
    }

    public aa7(na7 na7Var, byte b) {
        this.a = b;
        this.b = na7Var;
    }

    public aa7(na7 na7Var, mqa mqaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = na7Var;
    }
}
