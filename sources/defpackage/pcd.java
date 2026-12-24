package defpackage;
public final class pcd implements Runnable {
    public final byte a;
    public final ied b;

    public pcd(ied iedVar, byte b) {
        this.a = b;
        this.b = iedVar;
    }

    @Override
    public final void run() {
        boolean z;
        te5 te5Var;
        te5 te5Var2;
        byte b = this.a;
        ied iedVar = this.b;
        switch (b) {
            case 0:
                iedVar.presentFragment(new wgd());
                return;
            case 1:
                iedVar.presentFragment(new d2c());
                return;
            case 2:
                iedVar.I0();
                return;
            case 3:
                iedVar.J0();
                return;
            case 4:
                iedVar.S0(false);
                return;
            case 5:
                iedVar.t1();
                return;
            case 6:
                mgd mgdVar = iedVar.s0;
                if (mgdVar != null && (te5Var = iedVar.P0) != null) {
                    mgdVar.a0(te5Var);
                }
                te5 te5Var3 = iedVar.P0;
                if (te5Var3 != null && !te5Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (iedVar.o0 != z) {
                    iedVar.Z0(z);
                }
                if (z && iedVar.Q0) {
                    chd chdVar = iedVar.r0;
                    if (chdVar != null) {
                        chdVar.b(false);
                    }
                    if (!iedVar.o0) {
                        iedVar.Q0 = true;
                    } else {
                        iedVar.Q0 = false;
                        iedVar.n0 = 1;
                        gu1 gu1Var = iedVar.A0;
                        if (gu1Var != null) {
                            gu1Var.setPosition(1);
                        }
                    }
                }
                za zaVar = iedVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    iedVar.n1(true);
                    return;
                }
                return;
            case 7:
                iedVar.p0(false);
                return;
            case 8:
                iedVar.Q0();
                return;
            case 9:
                yuc yucVar = iedVar.C0[1];
                if (iedVar.n0 == 1 && yucVar != null && yucVar.K && (te5Var2 = iedVar.P0) != null && !te5Var2.i && !te5Var2.g && te5Var2.m == null && yucVar.i3.M0() >= yucVar.j3.H.size() - 3) {
                    iedVar.P0.f();
                    return;
                }
                return;
            case 10:
                iedVar.S0(true);
                return;
            case 11:
                iedVar.S0(false);
                return;
            case 12:
                iedVar.S0(false);
                return;
            case 13:
                if (iedVar.V.isAttachedToWindow()) {
                    if (!iedVar.a.canScrollVertically(-1)) {
                        iedVar.a.i3.g1(0, 0);
                    }
                    iedVar.V.requestLayout();
                    return;
                }
                return;
            case 14:
                iedVar.Y0 = null;
                return;
            case 15:
                iedVar.q0();
                return;
            case 16:
                iedVar.j1();
                return;
            case 17:
                d61.b0(iedVar).N(xo6.M0(2131745420, null), xo6.M0(2131751028, null)).j();
                return;
            case 18:
                iedVar.V.post(new pcd(iedVar, (byte) 13));
                return;
            default:
                iedVar.H0();
                return;
        }
    }
}
