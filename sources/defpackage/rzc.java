package defpackage;
public final class rzc implements Runnable {
    public final byte a;
    public final k1d b;

    public rzc(k1d k1dVar, byte b) {
        this.a = b;
        this.b = k1dVar;
    }

    @Override
    public final void run() {
        boolean z;
        u85 u85Var;
        u85 u85Var2;
        byte b = this.a;
        k1d k1dVar = this.b;
        switch (b) {
            case 0:
                k1dVar.presentFragment(new z3d());
                return;
            case 1:
                k1dVar.presentFragment(new yrb());
                return;
            case 2:
                k1dVar.B0();
                return;
            case 3:
                k1dVar.C0();
                return;
            case 4:
                k1dVar.L0(false);
                return;
            case 5:
                k1dVar.m1();
                return;
            case 6:
                p3d p3dVar = k1dVar.p0;
                if (p3dVar != null && (u85Var = k1dVar.M0) != null) {
                    p3dVar.a0(u85Var);
                }
                u85 u85Var3 = k1dVar.M0;
                if (u85Var3 != null && !u85Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (k1dVar.l0 != z) {
                    k1dVar.S0(z);
                }
                if (z && k1dVar.N0) {
                    e4d e4dVar = k1dVar.o0;
                    if (e4dVar != null) {
                        e4dVar.b(false);
                    }
                    if (!k1dVar.l0) {
                        k1dVar.N0 = true;
                    } else {
                        k1dVar.N0 = false;
                        k1dVar.k0 = 1;
                        rs1 rs1Var = k1dVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    }
                }
                za zaVar = k1dVar.a;
                if (zaVar != null && zaVar.h3 != null) {
                    k1dVar.g1(true);
                    return;
                }
                return;
            case 7:
                k1dVar.j0(false);
                return;
            case 8:
                k1dVar.J0();
                return;
            case 9:
                yjc yjcVar = k1dVar.z0[1];
                if (k1dVar.k0 == 1 && yjcVar != null && yjcVar.H && (u85Var2 = k1dVar.M0) != null && !u85Var2.i && !u85Var2.g && u85Var2.m == null && yjcVar.g3.M0() >= yjcVar.h3.E.size() - 3) {
                    k1dVar.M0.e();
                    return;
                }
                return;
            case 10:
                k1dVar.L0(true);
                return;
            case 11:
                k1dVar.L0(false);
                return;
            case 12:
                k1dVar.L0(false);
                return;
            case 13:
                if (k1dVar.S.isAttachedToWindow()) {
                    if (!k1dVar.a.canScrollVertically(-1)) {
                        k1dVar.a.g3.g1(0, 0);
                    }
                    k1dVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                k1dVar.V0 = null;
                return;
            case 15:
                k1dVar.k0();
                return;
            case 16:
                k1dVar.c1();
                return;
            case 17:
                m41.b0(k1dVar).N(ii6.M0(2131745501, null), ii6.M0(2131751064, null)).j();
                return;
            case 18:
                k1dVar.S.post(new rzc(k1dVar, (byte) 13));
                return;
            default:
                k1dVar.A0();
                return;
        }
    }
}
