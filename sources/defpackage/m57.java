package defpackage;

import android.os.Bundle;
public final class m57 implements y57 {
    public final byte a;
    public final z57 b;

    public m57(z57 z57Var, td9 td9Var) {
        this.a = (byte) 1;
        this.b = z57Var;
    }

    @Override
    public final void a(g47 g47Var) {
        byte b = this.a;
        z57 z57Var = this.b;
        switch (b) {
            case 0:
                z57Var.j.m(g47Var);
                return;
            case 1:
                i57 i57Var = z57Var.j;
                i57Var.t();
                if (i57Var.t.S0() != null) {
                    eyf eyfVar = i57Var.e;
                    i57Var.q(g47Var);
                    eyfVar.getClass();
                    v1f.c(new mla(-6));
                    return;
                }
                return;
            case 2:
                i57 i57Var2 = z57Var.j;
                i57Var2.t();
                i57Var2.t.S();
                return;
            case 3:
                i57 i57Var3 = z57Var.j;
                i57Var3.t();
                i57Var3.t.C();
                return;
            case 4:
                i57 i57Var4 = z57Var.j;
                i57Var4.t();
                i57Var4.t.L0();
                return;
            case 5:
                i57 i57Var5 = z57Var.j;
                i57Var5.t();
                i57Var5.t.K0();
                return;
            case 6:
                i57 i57Var6 = z57Var.j;
                i57Var6.getClass();
                zu5 c = v1f.c(Boolean.TRUE);
                e57 e57Var = new e57(i57Var6, g47Var, true);
                c.b(new dx4(c, e57Var, (byte) 0), new wg2(i57Var6, (byte) 3));
                return;
            case 7:
                i57 i57Var7 = z57Var.j;
                i57Var7.t();
                i57Var7.t.a();
                return;
            case 8:
                i57 i57Var8 = z57Var.j;
                i57Var8.t();
                i57Var8.t.stop();
                return;
            case 9:
                i57 i57Var9 = z57Var.j;
                i57Var9.t();
                br8 br8Var = i57Var9.t;
                if (spc.d0(br8Var, i57Var9.p)) {
                    spc.L(br8Var);
                    return;
                } else if (br8Var != null && br8Var.m0(1)) {
                    br8Var.c();
                    return;
                } else {
                    return;
                }
            case 10:
                i57 i57Var10 = z57Var.j;
                i57Var10.t();
                i57Var10.t.J0();
                return;
            case 11:
                i57 i57Var11 = z57Var.j;
                i57Var11.t();
                i57Var11.t.d0();
                return;
            default:
                i57 i57Var12 = z57Var.j;
                i57Var12.t();
                br8 br8Var2 = i57Var12.t;
                String str = spc.a;
                if (br8Var2 != null && br8Var2.m0(1)) {
                    br8Var2.c();
                    return;
                }
                return;
        }
    }

    public m57(z57 z57Var, byte b) {
        this.a = b;
        this.b = z57Var;
    }

    public m57(z57 z57Var, lka lkaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = z57Var;
    }
}
