package defpackage;

import android.os.Bundle;
public final class e47 implements q47 {
    public final byte a;
    public final r47 b;

    public e47(r47 r47Var, rb9 rb9Var) {
        this.a = (byte) 1;
        this.b = r47Var;
    }

    @Override
    public final void a(x27 x27Var) {
        byte b = this.a;
        r47 r47Var = this.b;
        switch (b) {
            case 0:
                r47Var.j.m(x27Var);
                return;
            case 1:
                a47 a47Var = r47Var.j;
                a47Var.t();
                if (a47Var.t.S0() != null) {
                    iuf iufVar = a47Var.e;
                    a47Var.q(x27Var);
                    iufVar.getClass();
                    dye.c(new jja(-6));
                    return;
                }
                return;
            case 2:
                a47 a47Var2 = r47Var.j;
                a47Var2.t();
                a47Var2.t.S();
                return;
            case 3:
                a47 a47Var3 = r47Var.j;
                a47Var3.t();
                a47Var3.t.C();
                return;
            case 4:
                a47 a47Var4 = r47Var.j;
                a47Var4.t();
                a47Var4.t.L0();
                return;
            case 5:
                a47 a47Var5 = r47Var.j;
                a47Var5.t();
                a47Var5.t.K0();
                return;
            case 6:
                a47 a47Var6 = r47Var.j;
                a47Var6.getClass();
                ku5 c = dye.c(Boolean.TRUE);
                w37 w37Var = new w37(a47Var6, x27Var, true);
                c.b(new tw4(c, w37Var, (byte) 0), new wg2(a47Var6, (byte) 3));
                return;
            case 7:
                a47 a47Var7 = r47Var.j;
                a47Var7.t();
                a47Var7.t.a();
                return;
            case 8:
                a47 a47Var8 = r47Var.j;
                a47Var8.t();
                a47Var8.t.stop();
                return;
            case 9:
                a47 a47Var9 = r47Var.j;
                a47Var9.t();
                fp8 fp8Var = a47Var9.t;
                if (gmc.d0(fp8Var, a47Var9.p)) {
                    gmc.L(fp8Var);
                    return;
                } else if (fp8Var != null && fp8Var.m0(1)) {
                    fp8Var.f();
                    return;
                } else {
                    return;
                }
            case 10:
                a47 a47Var10 = r47Var.j;
                a47Var10.t();
                a47Var10.t.J0();
                return;
            case 11:
                a47 a47Var11 = r47Var.j;
                a47Var11.t();
                a47Var11.t.d0();
                return;
            default:
                a47 a47Var12 = r47Var.j;
                a47Var12.t();
                fp8 fp8Var2 = a47Var12.t;
                String str = gmc.a;
                if (fp8Var2 != null && fp8Var2.m0(1)) {
                    fp8Var2.f();
                    return;
                }
                return;
        }
    }

    public e47(r47 r47Var, byte b) {
        this.a = b;
        this.b = r47Var;
    }

    public e47(r47 r47Var, jia jiaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = r47Var;
    }
}
