package defpackage;
public final class luc implements Runnable {
    public final byte a;
    public final dwc b;

    public luc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override
    public final void run() {
        boolean z;
        m55 m55Var;
        m55 m55Var2;
        byte b = this.a;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                dwcVar.presentFragment(new syc());
                return;
            case 1:
                dwcVar.presentFragment(new wmb());
                return;
            case 2:
                dwcVar.A0();
                return;
            case 3:
                dwcVar.B0();
                return;
            case 4:
                dwcVar.K0(false);
                return;
            case 5:
                dwcVar.l1();
                return;
            case 6:
                iyc iycVar = dwcVar.p0;
                if (iycVar != null && (m55Var = dwcVar.M0) != null) {
                    iycVar.a0(m55Var);
                }
                m55 m55Var3 = dwcVar.M0;
                if (m55Var3 != null && !m55Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (dwcVar.l0 != z) {
                    dwcVar.R0(z);
                }
                if (z && dwcVar.N0) {
                    yyc yycVar = dwcVar.o0;
                    if (yycVar != null) {
                        yycVar.b(false);
                    }
                    if (!dwcVar.l0) {
                        dwcVar.N0 = true;
                    } else {
                        dwcVar.N0 = false;
                        dwcVar.k0 = 1;
                        vr1 vr1Var = dwcVar.x0;
                        if (vr1Var != null) {
                            vr1Var.setPosition(1);
                        }
                    }
                }
                va vaVar = dwcVar.a;
                if (vaVar != null && vaVar.g3 != null) {
                    dwcVar.f1(true);
                    return;
                }
                return;
            case 7:
                dwcVar.i0(false);
                return;
            case 8:
                dwcVar.I0();
                return;
            case 9:
                vec vecVar = dwcVar.z0[1];
                if (dwcVar.k0 == 1 && vecVar != null && vecVar.H && (m55Var2 = dwcVar.M0) != null && !m55Var2.i && !m55Var2.g && m55Var2.m == null && vecVar.f3.M0() >= vecVar.g3.E.size() - 3) {
                    dwcVar.M0.e();
                    return;
                }
                return;
            case 10:
                dwcVar.K0(true);
                return;
            case 11:
                dwcVar.K0(false);
                return;
            case 12:
                dwcVar.K0(false);
                return;
            case 13:
                if (dwcVar.S.isAttachedToWindow()) {
                    if (!dwcVar.a.canScrollVertically(-1)) {
                        dwcVar.a.f3.g1(0, 0);
                    }
                    dwcVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                dwcVar.V0 = null;
                return;
            case 15:
                dwcVar.j0();
                return;
            case 16:
                dwcVar.b1();
                return;
            case 17:
                p31.b0(dwcVar).N(ue6.M0(2131745579, null), ue6.M0(2131751062, null)).j();
                return;
            case 18:
                dwcVar.S.post(new luc(dwcVar, (byte) 13));
                return;
            default:
                dwcVar.z0();
                return;
        }
    }
}
