package defpackage;

import android.os.Bundle;
public final class f17 implements s17 {
    public final byte a;
    public final t17 b;

    public f17(t17 t17Var, k79 k79Var) {
        this.a = (byte) 1;
        this.b = t17Var;
    }

    @Override
    public final void a(a07 a07Var) {
        byte b = this.a;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                t17Var.j.m(a07Var);
                return;
            case 1:
                b17 b17Var = t17Var.j;
                b17Var.t();
                if (b17Var.t.S0() != null) {
                    kpf kpfVar = b17Var.e;
                    b17Var.q(a07Var);
                    kpfVar.getClass();
                    fte.c(new efa(-6));
                    return;
                }
                return;
            case 2:
                b17 b17Var2 = t17Var.j;
                b17Var2.t();
                b17Var2.t.S();
                return;
            case 3:
                b17 b17Var3 = t17Var.j;
                b17Var3.t();
                b17Var3.t.C();
                return;
            case 4:
                b17 b17Var4 = t17Var.j;
                b17Var4.t();
                b17Var4.t.L0();
                return;
            case 5:
                b17 b17Var5 = t17Var.j;
                b17Var5.t();
                b17Var5.t.K0();
                return;
            case 6:
                b17 b17Var6 = t17Var.j;
                b17Var6.getClass();
                cr5 c = fte.c(Boolean.TRUE);
                x07 x07Var = new x07(b17Var6, a07Var, true);
                c.b(new vu4(c, x07Var, (byte) 0), new sf2(b17Var6, (byte) 3));
                return;
            case 7:
                b17 b17Var7 = t17Var.j;
                b17Var7.t();
                b17Var7.t.a();
                return;
            case 8:
                b17 b17Var8 = t17Var.j;
                b17Var8.t();
                b17Var8.t.stop();
                return;
            case 9:
                b17 b17Var9 = t17Var.j;
                b17Var9.t();
                el8 el8Var = b17Var9.t;
                if (mhc.d0(el8Var, b17Var9.p)) {
                    mhc.L(el8Var);
                    return;
                } else if (el8Var != null && el8Var.m0(1)) {
                    el8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                b17 b17Var10 = t17Var.j;
                b17Var10.t();
                b17Var10.t.J0();
                return;
            case 11:
                b17 b17Var11 = t17Var.j;
                b17Var11.t();
                b17Var11.t.d0();
                return;
            default:
                b17 b17Var12 = t17Var.j;
                b17Var12.t();
                el8 el8Var2 = b17Var12.t;
                String str = mhc.a;
                if (el8Var2 != null && el8Var2.m0(1)) {
                    el8Var2.b();
                    return;
                }
                return;
        }
    }

    public f17(t17 t17Var, byte b) {
        this.a = b;
        this.b = t17Var;
    }

    public f17(t17 t17Var, fea feaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = t17Var;
    }
}
