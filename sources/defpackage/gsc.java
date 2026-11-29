package defpackage;
public final class gsc implements Runnable {
    public final byte a;
    public final ytc b;

    public gsc(ytc ytcVar, byte b) {
        this.a = b;
        this.b = ytcVar;
    }

    @Override
    public final void run() {
        boolean z;
        q45 q45Var;
        q45 q45Var2;
        byte b = this.a;
        ytc ytcVar = this.b;
        switch (b) {
            case 0:
                cwc cwcVar = ytcVar.k0;
                if (cwcVar != null && (q45Var = ytcVar.H0) != null) {
                    cwcVar.a0(q45Var);
                }
                q45 q45Var3 = ytcVar.H0;
                if (q45Var3 != null && !q45Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (ytcVar.g0 != z) {
                    ytcVar.O0(z);
                }
                if (z && ytcVar.I0) {
                    twc twcVar = ytcVar.j0;
                    if (twcVar != null) {
                        twcVar.b(false);
                    }
                    if (!ytcVar.g0) {
                        ytcVar.I0 = true;
                    } else {
                        ytcVar.I0 = false;
                        ytcVar.f0 = 1;
                        is1 is1Var = ytcVar.s0;
                        if (is1Var != null) {
                            is1Var.setPosition(1);
                        }
                    }
                }
                wa waVar = ytcVar.a;
                if (waVar != null && waVar.g3 != null) {
                    ytcVar.b1(true);
                    return;
                }
                return;
            case 1:
                ytcVar.i0(false);
                return;
            case 2:
                ytcVar.G0();
                return;
            case 3:
                scc sccVar = ytcVar.u0[1];
                if (ytcVar.f0 == 1 && sccVar != null && sccVar.H && (q45Var2 = ytcVar.H0) != null && !q45Var2.i && !q45Var2.g && q45Var2.m == null && sccVar.f3.M0() >= sccVar.g3.E.size() - 3) {
                    ytcVar.H0.e();
                    return;
                }
                return;
            case 4:
                if (ytcVar.S.isAttachedToWindow()) {
                    if (!ytcVar.a.canScrollVertically(-1)) {
                        ytcVar.a.f3.g1(0, 0);
                    }
                    ytcVar.S.requestLayout();
                    return;
                }
                return;
            case 5:
                ytcVar.j0();
                return;
            case 6:
                ytcVar.X0();
                return;
            case 7:
                ytcVar.Q0 = null;
                return;
            case 8:
                ytcVar.S.post(new gsc(ytcVar, (byte) 4));
                return;
            case 9:
                d41.b0(ytcVar).N(nd6.M0(2131745557, null), nd6.M0(2131751038, null)).j();
                return;
            case 10:
                ytcVar.z0();
                return;
            case 11:
                ytcVar.presentFragment(new mwc());
                return;
            default:
                ytcVar.presentFragment(new tkb());
                return;
        }
    }
}
