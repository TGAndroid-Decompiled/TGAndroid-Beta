package defpackage;

import android.os.Bundle;
public final class eb7 implements rb7 {
    public final byte a;
    public final sb7 b;

    public eb7(sb7 sb7Var, ik9 ik9Var) {
        this.a = (byte) 1;
        this.b = sb7Var;
    }

    @Override
    public final void a(z97 z97Var) {
        byte b = this.a;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                sb7Var.j.m(z97Var);
                return;
            case 1:
                ab7 ab7Var = sb7Var.j;
                ab7Var.t();
                if (ab7Var.t.S0() != null) {
                    wph wphVar = ab7Var.e;
                    ab7Var.q(z97Var);
                    wphVar.getClass();
                    kvg.c(new usa(-6));
                    return;
                }
                return;
            case 2:
                ab7 ab7Var2 = sb7Var.j;
                ab7Var2.t();
                ab7Var2.t.S();
                return;
            case 3:
                ab7 ab7Var3 = sb7Var.j;
                ab7Var3.t();
                ab7Var3.t.C();
                return;
            case 4:
                ab7 ab7Var4 = sb7Var.j;
                ab7Var4.t();
                ab7Var4.t.L0();
                return;
            case 5:
                ab7 ab7Var5 = sb7Var.j;
                ab7Var5.t();
                ab7Var5.t.K0();
                return;
            case 6:
                ab7 ab7Var6 = sb7Var.j;
                ab7Var6.getClass();
                i06 c = kvg.c(Boolean.TRUE);
                wa7 wa7Var = new wa7(ab7Var6, z97Var, true);
                c.b(new z15(c, wa7Var, (byte) 0), new ui2(ab7Var6, (byte) 2));
                return;
            case 7:
                ab7 ab7Var7 = sb7Var.j;
                ab7Var7.t();
                ab7Var7.t.d();
                return;
            case 8:
                ab7 ab7Var8 = sb7Var.j;
                ab7Var8.t();
                ab7Var8.t.stop();
                return;
            case 9:
                ab7 ab7Var9 = sb7Var.j;
                ab7Var9.t();
                kx8 kx8Var = ab7Var9.t;
                if (ghe.i0(kx8Var, ab7Var9.p)) {
                    ghe.N(kx8Var);
                    return;
                } else if (kx8Var != null && kx8Var.m0(1)) {
                    kx8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                ab7 ab7Var10 = sb7Var.j;
                ab7Var10.t();
                ab7Var10.t.J0();
                return;
            case 11:
                ab7 ab7Var11 = sb7Var.j;
                ab7Var11.t();
                ab7Var11.t.d0();
                return;
            default:
                ab7 ab7Var12 = sb7Var.j;
                ab7Var12.t();
                kx8 kx8Var2 = ab7Var12.t;
                String str = ghe.a;
                if (kx8Var2 != null && kx8Var2.m0(1)) {
                    kx8Var2.b();
                    return;
                }
                return;
        }
    }

    public eb7(sb7 sb7Var, byte b) {
        this.a = b;
        this.b = sb7Var;
    }

    public eb7(sb7 sb7Var, vra vraVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = sb7Var;
    }
}
