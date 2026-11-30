package defpackage;

import android.os.Bundle;
public final class gz6 implements tz6 {
    public final byte a;
    public final uz6 b;

    public gz6(uz6 uz6Var, a59 a59Var) {
        this.a = (byte) 1;
        this.b = uz6Var;
    }

    @Override
    public final void a(by6 by6Var) {
        byte b = this.a;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                uz6Var.j.m(by6Var);
                return;
            case 1:
                cz6 cz6Var = uz6Var.j;
                cz6Var.t();
                if (cz6Var.t.S0() != null) {
                    pmf pmfVar = cz6Var.e;
                    cz6Var.q(by6Var);
                    pmfVar.getClass();
                    cqe.c(new tca(-6));
                    return;
                }
                return;
            case 2:
                cz6 cz6Var2 = uz6Var.j;
                cz6Var2.t();
                cz6Var2.t.S();
                return;
            case 3:
                cz6 cz6Var3 = uz6Var.j;
                cz6Var3.t();
                cz6Var3.t.C();
                return;
            case 4:
                cz6 cz6Var4 = uz6Var.j;
                cz6Var4.t();
                cz6Var4.t.L0();
                return;
            case 5:
                cz6 cz6Var5 = uz6Var.j;
                cz6Var5.t();
                cz6Var5.t.K0();
                return;
            case 6:
                cz6 cz6Var6 = uz6Var.j;
                cz6Var6.getClass();
                cp5 c = cqe.c(Boolean.TRUE);
                yy6 yy6Var = new yy6(cz6Var6, by6Var, true);
                c.b(new ut4(c, yy6Var, (byte) 0), new ye2(cz6Var6, (byte) 3));
                return;
            case 7:
                cz6 cz6Var7 = uz6Var.j;
                cz6Var7.t();
                cz6Var7.t.a();
                return;
            case 8:
                cz6 cz6Var8 = uz6Var.j;
                cz6Var8.t();
                cz6Var8.t.stop();
                return;
            case 9:
                cz6 cz6Var9 = uz6Var.j;
                cz6Var9.t();
                qi8 qi8Var = cz6Var9.t;
                if (xec.d0(qi8Var, cz6Var9.p)) {
                    xec.L(qi8Var);
                    return;
                } else if (qi8Var != null && qi8Var.m0(1)) {
                    qi8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                cz6 cz6Var10 = uz6Var.j;
                cz6Var10.t();
                cz6Var10.t.J0();
                return;
            case 11:
                cz6 cz6Var11 = uz6Var.j;
                cz6Var11.t();
                cz6Var11.t.d0();
                return;
            default:
                cz6 cz6Var12 = uz6Var.j;
                cz6Var12.t();
                qi8 qi8Var2 = cz6Var12.t;
                String str = xec.a;
                if (qi8Var2 != null && qi8Var2.m0(1)) {
                    qi8Var2.b();
                    return;
                }
                return;
        }
    }

    public gz6(uz6 uz6Var, byte b) {
        this.a = b;
        this.b = uz6Var;
    }

    public gz6(uz6 uz6Var, uba ubaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = uz6Var;
    }
}
