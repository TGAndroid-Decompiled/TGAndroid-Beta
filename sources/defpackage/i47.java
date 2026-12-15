package defpackage;

import android.os.Bundle;
public final class i47 implements u47 {
    public final byte a;
    public final v47 b;

    public i47(v47 v47Var, vb9 vb9Var) {
        this.a = (byte) 1;
        this.b = v47Var;
    }

    @Override
    public final void a(b37 b37Var) {
        byte b = this.a;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                v47Var.j.m(b37Var);
                return;
            case 1:
                e47 e47Var = v47Var.j;
                e47Var.t();
                if (e47Var.t.S0() != null) {
                    uuf uufVar = e47Var.e;
                    e47Var.q(b37Var);
                    uufVar.getClass();
                    pye.c(new nja(-6));
                    return;
                }
                return;
            case 2:
                e47 e47Var2 = v47Var.j;
                e47Var2.t();
                e47Var2.t.S();
                return;
            case 3:
                e47 e47Var3 = v47Var.j;
                e47Var3.t();
                e47Var3.t.C();
                return;
            case 4:
                e47 e47Var4 = v47Var.j;
                e47Var4.t();
                e47Var4.t.L0();
                return;
            case 5:
                e47 e47Var5 = v47Var.j;
                e47Var5.t();
                e47Var5.t.K0();
                return;
            case 6:
                e47 e47Var6 = v47Var.j;
                e47Var6.getClass();
                nu5 c = pye.c(Boolean.TRUE);
                a47 a47Var = new a47(e47Var6, b37Var, true);
                c.b(new ww4(c, a47Var, (byte) 0), new wg2(e47Var6, (byte) 3));
                return;
            case 7:
                e47 e47Var7 = v47Var.j;
                e47Var7.t();
                e47Var7.t.a();
                return;
            case 8:
                e47 e47Var8 = v47Var.j;
                e47Var8.t();
                e47Var8.t.stop();
                return;
            case 9:
                e47 e47Var9 = v47Var.j;
                e47Var9.t();
                jp8 jp8Var = e47Var9.t;
                if (pmc.d0(jp8Var, e47Var9.p)) {
                    pmc.L(jp8Var);
                    return;
                } else if (jp8Var != null && jp8Var.m0(1)) {
                    jp8Var.f();
                    return;
                } else {
                    return;
                }
            case 10:
                e47 e47Var10 = v47Var.j;
                e47Var10.t();
                e47Var10.t.J0();
                return;
            case 11:
                e47 e47Var11 = v47Var.j;
                e47Var11.t();
                e47Var11.t.d0();
                return;
            default:
                e47 e47Var12 = v47Var.j;
                e47Var12.t();
                jp8 jp8Var2 = e47Var12.t;
                String str = pmc.a;
                if (jp8Var2 != null && jp8Var2.m0(1)) {
                    jp8Var2.f();
                    return;
                }
                return;
        }
    }

    public i47(v47 v47Var, byte b) {
        this.a = b;
        this.b = v47Var;
    }

    public i47(v47 v47Var, nia niaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = v47Var;
    }
}
