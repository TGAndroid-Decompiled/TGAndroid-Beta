package defpackage;
public final class gvc implements Runnable {
    public final byte a;
    public final ywc b;

    public gvc(ywc ywcVar, byte b) {
        this.a = b;
        this.b = ywcVar;
    }

    @Override
    public final void run() {
        boolean z;
        h65 h65Var;
        h65 h65Var2;
        byte b = this.a;
        ywc ywcVar = this.b;
        switch (b) {
            case 0:
                ywcVar.presentFragment(new nzc());
                return;
            case 1:
                ywcVar.presentFragment(new pnb());
                return;
            case 2:
                ywcVar.A0();
                return;
            case 3:
                ywcVar.B0();
                return;
            case 4:
                ywcVar.K0(false);
                return;
            case 5:
                ywcVar.l1();
                return;
            case 6:
                ezc ezcVar = ywcVar.p0;
                if (ezcVar != null && (h65Var = ywcVar.M0) != null) {
                    ezcVar.a0(h65Var);
                }
                h65 h65Var3 = ywcVar.M0;
                if (h65Var3 != null && !h65Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (ywcVar.l0 != z) {
                    ywcVar.R0(z);
                }
                if (z && ywcVar.N0) {
                    tzc tzcVar = ywcVar.o0;
                    if (tzcVar != null) {
                        tzcVar.b(false);
                    }
                    if (!ywcVar.l0) {
                        ywcVar.N0 = true;
                    } else {
                        ywcVar.N0 = false;
                        ywcVar.k0 = 1;
                        is1 is1Var = ywcVar.x0;
                        if (is1Var != null) {
                            is1Var.setPosition(1);
                        }
                    }
                }
                wa waVar = ywcVar.a;
                if (waVar != null && waVar.g3 != null) {
                    ywcVar.f1(true);
                    return;
                }
                return;
            case 7:
                ywcVar.i0(false);
                return;
            case 8:
                ywcVar.I0();
                return;
            case 9:
                qfc qfcVar = ywcVar.z0[1];
                if (ywcVar.k0 == 1 && qfcVar != null && qfcVar.H && (h65Var2 = ywcVar.M0) != null && !h65Var2.i && !h65Var2.g && h65Var2.m == null && qfcVar.f3.M0() >= qfcVar.g3.E.size() - 3) {
                    ywcVar.M0.e();
                    return;
                }
                return;
            case 10:
                ywcVar.K0(true);
                return;
            case 11:
                ywcVar.K0(false);
                return;
            case 12:
                ywcVar.K0(false);
                return;
            case 13:
                if (ywcVar.S.isAttachedToWindow()) {
                    if (!ywcVar.a.canScrollVertically(-1)) {
                        ywcVar.a.f3.g1(0, 0);
                    }
                    ywcVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                ywcVar.V0 = null;
                return;
            case 15:
                ywcVar.j0();
                return;
            case 16:
                ywcVar.b1();
                return;
            case 17:
                b41.b0(ywcVar).N(pf6.M0(2131745576, null), pf6.M0(2131751062, null)).j();
                return;
            case 18:
                ywcVar.S.post(new gvc(ywcVar, (byte) 13));
                return;
            default:
                ywcVar.z0();
                return;
        }
    }
}
