package defpackage;
public final class juc implements Runnable {
    public final byte a;
    public final cwc b;

    public juc(cwc cwcVar, byte b) {
        this.a = b;
        this.b = cwcVar;
    }

    @Override
    public final void run() {
        boolean z;
        n55 n55Var;
        n55 n55Var2;
        byte b = this.a;
        cwc cwcVar = this.b;
        switch (b) {
            case 0:
                cwcVar.presentFragment(new ryc());
                return;
            case 1:
                cwcVar.presentFragment(new vmb());
                return;
            case 2:
                cwcVar.z0();
                return;
            case 3:
                cwcVar.A0();
                return;
            case 4:
                cwcVar.J0(false);
                return;
            case 5:
                cwcVar.k1();
                return;
            case 6:
                hyc hycVar = cwcVar.p0;
                if (hycVar != null && (n55Var = cwcVar.M0) != null) {
                    hycVar.a0(n55Var);
                }
                n55 n55Var3 = cwcVar.M0;
                if (n55Var3 != null && !n55Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (cwcVar.l0 != z) {
                    cwcVar.Q0(z);
                }
                if (z && cwcVar.N0) {
                    wyc wycVar = cwcVar.o0;
                    if (wycVar != null) {
                        wycVar.b(false);
                    }
                    if (!cwcVar.l0) {
                        cwcVar.N0 = true;
                    } else {
                        cwcVar.N0 = false;
                        cwcVar.k0 = 1;
                        vr1 vr1Var = cwcVar.x0;
                        if (vr1Var != null) {
                            vr1Var.setPosition(1);
                        }
                    }
                }
                va vaVar = cwcVar.a;
                if (vaVar != null && vaVar.g3 != null) {
                    cwcVar.e1(true);
                    return;
                }
                return;
            case 7:
                cwcVar.h0(false);
                return;
            case 8:
                cwcVar.H0();
                return;
            case 9:
                tec tecVar = cwcVar.z0[1];
                if (cwcVar.k0 == 1 && tecVar != null && tecVar.H && (n55Var2 = cwcVar.M0) != null && !n55Var2.i && !n55Var2.g && n55Var2.m == null && tecVar.f3.M0() >= tecVar.g3.E.size() - 3) {
                    cwcVar.M0.e();
                    return;
                }
                return;
            case 10:
                cwcVar.J0(true);
                return;
            case 11:
                cwcVar.J0(false);
                return;
            case 12:
                cwcVar.J0(false);
                return;
            case 13:
                if (cwcVar.S.isAttachedToWindow()) {
                    if (!cwcVar.a.canScrollVertically(-1)) {
                        cwcVar.a.f3.g1(0, 0);
                    }
                    cwcVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                cwcVar.V0 = null;
                return;
            case 15:
                cwcVar.i0();
                return;
            case 16:
                cwcVar.a1();
                return;
            case 17:
                p31.b0(cwcVar).N(ve6.M0(2131745581, null), ve6.M0(2131751062, null)).j();
                return;
            case 18:
                cwcVar.S.post(new juc(cwcVar, (byte) 13));
                return;
            default:
                cwcVar.y0();
                return;
        }
    }
}
