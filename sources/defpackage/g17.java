package defpackage;

import android.os.Bundle;
public final class g17 implements t17 {
    public final byte a;
    public final u17 b;

    public g17(u17 u17Var, i79 i79Var) {
        this.a = (byte) 1;
        this.b = u17Var;
    }

    @Override
    public final void a(b07 b07Var) {
        byte b = this.a;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                u17Var.j.m(b07Var);
                return;
            case 1:
                c17 c17Var = u17Var.j;
                c17Var.t();
                if (c17Var.t.S0() != null) {
                    jpf jpfVar = c17Var.e;
                    c17Var.q(b07Var);
                    jpfVar.getClass();
                    ete.c(new dfa(-6));
                    return;
                }
                return;
            case 2:
                c17 c17Var2 = u17Var.j;
                c17Var2.t();
                c17Var2.t.S();
                return;
            case 3:
                c17 c17Var3 = u17Var.j;
                c17Var3.t();
                c17Var3.t.C();
                return;
            case 4:
                c17 c17Var4 = u17Var.j;
                c17Var4.t();
                c17Var4.t.L0();
                return;
            case 5:
                c17 c17Var5 = u17Var.j;
                c17Var5.t();
                c17Var5.t.K0();
                return;
            case 6:
                c17 c17Var6 = u17Var.j;
                c17Var6.getClass();
                dr5 c = ete.c(Boolean.TRUE);
                y07 y07Var = new y07(c17Var6, b07Var, true);
                c.b(new wu4(c, y07Var, (byte) 0), new sf2(c17Var6, (byte) 3));
                return;
            case 7:
                c17 c17Var7 = u17Var.j;
                c17Var7.t();
                c17Var7.t.a();
                return;
            case 8:
                c17 c17Var8 = u17Var.j;
                c17Var8.t();
                c17Var8.t.stop();
                return;
            case 9:
                c17 c17Var9 = u17Var.j;
                c17Var9.t();
                cl8 cl8Var = c17Var9.t;
                if (jhc.d0(cl8Var, c17Var9.p)) {
                    jhc.L(cl8Var);
                    return;
                } else if (cl8Var != null && cl8Var.m0(1)) {
                    cl8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                c17 c17Var10 = u17Var.j;
                c17Var10.t();
                c17Var10.t.J0();
                return;
            case 11:
                c17 c17Var11 = u17Var.j;
                c17Var11.t();
                c17Var11.t.d0();
                return;
            default:
                c17 c17Var12 = u17Var.j;
                c17Var12.t();
                cl8 cl8Var2 = c17Var12.t;
                String str = jhc.a;
                if (cl8Var2 != null && cl8Var2.m0(1)) {
                    cl8Var2.b();
                    return;
                }
                return;
        }
    }

    public g17(u17 u17Var, byte b) {
        this.a = b;
        this.b = u17Var;
    }

    public g17(u17 u17Var, eea eeaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = u17Var;
    }
}
