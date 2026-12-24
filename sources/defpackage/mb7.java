package defpackage;

import android.os.Bundle;
public final class mb7 implements zb7 {
    public final byte a;
    public final ac7 b;

    public mb7(ac7 ac7Var, ok9 ok9Var) {
        this.a = (byte) 1;
        this.b = ac7Var;
    }

    @Override
    public final void a(ha7 ha7Var) {
        byte b = this.a;
        ac7 ac7Var = this.b;
        switch (b) {
            case 0:
                ac7Var.j.m(ha7Var);
                return;
            case 1:
                ib7 ib7Var = ac7Var.j;
                ib7Var.t();
                if (ib7Var.t.S0() != null) {
                    q6g q6gVar = ib7Var.e;
                    ib7Var.q(ha7Var);
                    q6gVar.getClass();
                    ybf.c(new cta(-6));
                    return;
                }
                return;
            case 2:
                ib7 ib7Var2 = ac7Var.j;
                ib7Var2.t();
                ib7Var2.t.S();
                return;
            case 3:
                ib7 ib7Var3 = ac7Var.j;
                ib7Var3.t();
                ib7Var3.t.C();
                return;
            case 4:
                ib7 ib7Var4 = ac7Var.j;
                ib7Var4.t();
                ib7Var4.t.L0();
                return;
            case 5:
                ib7 ib7Var5 = ac7Var.j;
                ib7Var5.t();
                ib7Var5.t.K0();
                return;
            case 6:
                ib7 ib7Var6 = ac7Var.j;
                ib7Var6.getClass();
                q06 c = ybf.c(Boolean.TRUE);
                eb7 eb7Var = new eb7(ib7Var6, ha7Var, true);
                c.b(new f25(c, eb7Var, (byte) 0), new dj2(ib7Var6, (byte) 2));
                return;
            case 7:
                ib7 ib7Var7 = ac7Var.j;
                ib7Var7.t();
                ib7Var7.t.d();
                return;
            case 8:
                ib7 ib7Var8 = ac7Var.j;
                ib7Var8.t();
                ib7Var8.t.stop();
                return;
            case 9:
                ib7 ib7Var9 = ac7Var.j;
                ib7Var9.t();
                px8 px8Var = ib7Var9.t;
                if (ayc.i0(px8Var, ib7Var9.p)) {
                    ayc.N(px8Var);
                    return;
                } else if (px8Var != null && px8Var.m0(1)) {
                    px8Var.a();
                    return;
                } else {
                    return;
                }
            case 10:
                ib7 ib7Var10 = ac7Var.j;
                ib7Var10.t();
                ib7Var10.t.J0();
                return;
            case 11:
                ib7 ib7Var11 = ac7Var.j;
                ib7Var11.t();
                ib7Var11.t.d0();
                return;
            default:
                ib7 ib7Var12 = ac7Var.j;
                ib7Var12.t();
                px8 px8Var2 = ib7Var12.t;
                String str = ayc.a;
                if (px8Var2 != null && px8Var2.m0(1)) {
                    px8Var2.a();
                    return;
                }
                return;
        }
    }

    public mb7(ac7 ac7Var, byte b) {
        this.a = b;
        this.b = ac7Var;
    }

    public mb7(ac7 ac7Var, dsa dsaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = ac7Var;
    }
}
