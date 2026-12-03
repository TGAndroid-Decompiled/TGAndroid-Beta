package defpackage;
public final class fvc implements Runnable {
    public final byte a;
    public final xwc b;

    public fvc(xwc xwcVar, byte b) {
        this.a = b;
        this.b = xwcVar;
    }

    @Override
    public final void run() {
        boolean z;
        g65 g65Var;
        g65 g65Var2;
        byte b = this.a;
        xwc xwcVar = this.b;
        switch (b) {
            case 0:
                xwcVar.presentFragment(new mzc());
                return;
            case 1:
                xwcVar.presentFragment(new onb());
                return;
            case 2:
                xwcVar.A0();
                return;
            case 3:
                xwcVar.B0();
                return;
            case 4:
                xwcVar.K0(false);
                return;
            case 5:
                xwcVar.l1();
                return;
            case 6:
                dzc dzcVar = xwcVar.p0;
                if (dzcVar != null && (g65Var = xwcVar.M0) != null) {
                    dzcVar.a0(g65Var);
                }
                g65 g65Var3 = xwcVar.M0;
                if (g65Var3 != null && !g65Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (xwcVar.l0 != z) {
                    xwcVar.R0(z);
                }
                if (z && xwcVar.N0) {
                    szc szcVar = xwcVar.o0;
                    if (szcVar != null) {
                        szcVar.b(false);
                    }
                    if (!xwcVar.l0) {
                        xwcVar.N0 = true;
                    } else {
                        xwcVar.N0 = false;
                        xwcVar.k0 = 1;
                        is1 is1Var = xwcVar.x0;
                        if (is1Var != null) {
                            is1Var.setPosition(1);
                        }
                    }
                }
                wa waVar = xwcVar.a;
                if (waVar != null && waVar.g3 != null) {
                    xwcVar.f1(true);
                    return;
                }
                return;
            case 7:
                xwcVar.i0(false);
                return;
            case 8:
                xwcVar.I0();
                return;
            case 9:
                pfc pfcVar = xwcVar.z0[1];
                if (xwcVar.k0 == 1 && pfcVar != null && pfcVar.H && (g65Var2 = xwcVar.M0) != null && !g65Var2.i && !g65Var2.g && g65Var2.m == null && pfcVar.f3.M0() >= pfcVar.g3.E.size() - 3) {
                    xwcVar.M0.e();
                    return;
                }
                return;
            case 10:
                xwcVar.K0(true);
                return;
            case 11:
                xwcVar.K0(false);
                return;
            case 12:
                xwcVar.K0(false);
                return;
            case 13:
                if (xwcVar.S.isAttachedToWindow()) {
                    if (!xwcVar.a.canScrollVertically(-1)) {
                        xwcVar.a.f3.g1(0, 0);
                    }
                    xwcVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                xwcVar.V0 = null;
                return;
            case 15:
                xwcVar.j0();
                return;
            case 16:
                xwcVar.b1();
                return;
            case 17:
                b41.b0(xwcVar).N(of6.M0(2131745576, null), of6.M0(2131751062, null)).j();
                return;
            case 18:
                xwcVar.S.post(new fvc(xwcVar, (byte) 13));
                return;
            default:
                xwcVar.z0();
                return;
        }
    }
}
