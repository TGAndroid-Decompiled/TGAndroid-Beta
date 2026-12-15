package defpackage;
public final class pzc implements Runnable {
    public final byte a;
    public final i1d b;

    public pzc(i1d i1dVar, byte b) {
        this.a = b;
        this.b = i1dVar;
    }

    @Override
    public final void run() {
        boolean z;
        t85 t85Var;
        t85 t85Var2;
        byte b = this.a;
        i1d i1dVar = this.b;
        switch (b) {
            case 0:
                i1dVar.presentFragment(new x3d());
                return;
            case 1:
                i1dVar.presentFragment(new urb());
                return;
            case 2:
                i1dVar.B0();
                return;
            case 3:
                i1dVar.C0();
                return;
            case 4:
                i1dVar.L0(false);
                return;
            case 5:
                i1dVar.m1();
                return;
            case 6:
                n3d n3dVar = i1dVar.p0;
                if (n3dVar != null && (t85Var = i1dVar.M0) != null) {
                    n3dVar.a0(t85Var);
                }
                t85 t85Var3 = i1dVar.M0;
                if (t85Var3 != null && !t85Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (i1dVar.l0 != z) {
                    i1dVar.S0(z);
                }
                if (z && i1dVar.N0) {
                    c4d c4dVar = i1dVar.o0;
                    if (c4dVar != null) {
                        c4dVar.b(false);
                    }
                    if (!i1dVar.l0) {
                        i1dVar.N0 = true;
                    } else {
                        i1dVar.N0 = false;
                        i1dVar.k0 = 1;
                        rs1 rs1Var = i1dVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    }
                }
                za zaVar = i1dVar.a;
                if (zaVar != null && zaVar.h3 != null) {
                    i1dVar.g1(true);
                    return;
                }
                return;
            case 7:
                i1dVar.j0(false);
                return;
            case 8:
                i1dVar.J0();
                return;
            case 9:
                wjc wjcVar = i1dVar.z0[1];
                if (i1dVar.k0 == 1 && wjcVar != null && wjcVar.H && (t85Var2 = i1dVar.M0) != null && !t85Var2.i && !t85Var2.g && t85Var2.m == null && wjcVar.g3.M0() >= wjcVar.h3.E.size() - 3) {
                    i1dVar.M0.e();
                    return;
                }
                return;
            case 10:
                i1dVar.L0(true);
                return;
            case 11:
                i1dVar.L0(false);
                return;
            case 12:
                i1dVar.L0(false);
                return;
            case 13:
                if (i1dVar.S.isAttachedToWindow()) {
                    if (!i1dVar.a.canScrollVertically(-1)) {
                        i1dVar.a.g3.g1(0, 0);
                    }
                    i1dVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                i1dVar.V0 = null;
                return;
            case 15:
                i1dVar.k0();
                return;
            case 16:
                i1dVar.c1();
                return;
            case 17:
                m41.b0(i1dVar).N(hi6.M0(2131745501, null), hi6.M0(2131751064, null)).j();
                return;
            case 18:
                i1dVar.S.post(new pzc(i1dVar, (byte) 13));
                return;
            default:
                i1dVar.A0();
                return;
        }
    }
}
