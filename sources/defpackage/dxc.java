package defpackage;
public final class dxc implements Runnable {
    public final byte a;
    public final wyc b;

    public dxc(wyc wycVar, byte b) {
        this.a = b;
        this.b = wycVar;
    }

    @Override
    public final void run() {
        boolean z;
        w65 w65Var;
        w65 w65Var2;
        byte b = this.a;
        wyc wycVar = this.b;
        switch (b) {
            case 0:
                wycVar.presentFragment(new j1d());
                return;
            case 1:
                wycVar.presentFragment(new kpb());
                return;
            case 2:
                wycVar.A0();
                return;
            case 3:
                wycVar.B0();
                return;
            case 4:
                wycVar.K0(false);
                return;
            case 5:
                wycVar.l1();
                return;
            case 6:
                a1d a1dVar = wycVar.p0;
                if (a1dVar != null && (w65Var = wycVar.M0) != null) {
                    a1dVar.a0(w65Var);
                }
                w65 w65Var3 = wycVar.M0;
                if (w65Var3 != null && !w65Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (wycVar.l0 != z) {
                    wycVar.R0(z);
                }
                if (z && wycVar.N0) {
                    o1d o1dVar = wycVar.o0;
                    if (o1dVar != null) {
                        o1dVar.b(false);
                    }
                    if (!wycVar.l0) {
                        wycVar.N0 = true;
                    } else {
                        wycVar.N0 = false;
                        wycVar.k0 = 1;
                        os1 os1Var = wycVar.x0;
                        if (os1Var != null) {
                            os1Var.setPosition(1);
                        }
                    }
                }
                ya yaVar = wycVar.a;
                if (yaVar != null && yaVar.h3 != null) {
                    wycVar.f1(true);
                    return;
                }
                return;
            case 7:
                wycVar.i0(false);
                return;
            case 8:
                wycVar.I0();
                return;
            case 9:
                mhc mhcVar = wycVar.z0[1];
                if (wycVar.k0 == 1 && mhcVar != null && mhcVar.H && (w65Var2 = wycVar.M0) != null && !w65Var2.i && !w65Var2.g && w65Var2.m == null && mhcVar.g3.M0() >= mhcVar.h3.E.size() - 3) {
                    wycVar.M0.e();
                    return;
                }
                return;
            case 10:
                wycVar.K0(true);
                return;
            case 11:
                wycVar.K0(false);
                return;
            case 12:
                wycVar.K0(false);
                return;
            case 13:
                if (wycVar.S.isAttachedToWindow()) {
                    if (!wycVar.a.canScrollVertically(-1)) {
                        wycVar.a.g3.g1(0, 0);
                    }
                    wycVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                wycVar.V0 = null;
                return;
            case 15:
                wycVar.j0();
                return;
            case 16:
                wycVar.b1();
                return;
            case 17:
                h41.b0(wycVar).N(fg6.M0(2131745534, null), fg6.M0(2131751063, null)).j();
                return;
            case 18:
                wycVar.S.post(new dxc(wycVar, (byte) 13));
                return;
            default:
                wycVar.z0();
                return;
        }
    }
}
