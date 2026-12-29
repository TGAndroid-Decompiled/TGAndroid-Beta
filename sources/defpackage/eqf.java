package defpackage;
public final class eqf implements Runnable {
    public final byte a;
    public final wrf b;

    public eqf(wrf wrfVar, byte b) {
        this.a = b;
        this.b = wrfVar;
    }

    @Override
    public final void run() {
        boolean z;
        ka5 ka5Var;
        ka5 ka5Var2;
        byte b = this.a;
        wrf wrfVar = this.b;
        switch (b) {
            case 0:
                wrfVar.presentFragment(new luf());
                return;
            case 1:
                wrfVar.presentFragment(new wfe());
                return;
            case 2:
                wrfVar.I0();
                return;
            case 3:
                wrfVar.J0();
                return;
            case 4:
                wrfVar.U0(false);
                return;
            case 5:
                wrfVar.w1();
                return;
            case 6:
                auf aufVar = wrfVar.s0;
                if (aufVar != null && (ka5Var = wrfVar.P0) != null) {
                    aufVar.a0(ka5Var);
                }
                ka5 ka5Var3 = wrfVar.P0;
                if (ka5Var3 != null && !ka5Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (wrfVar.o0 != z) {
                    wrfVar.b1(z);
                }
                if (z && wrfVar.Q0) {
                    quf qufVar = wrfVar.r0;
                    if (qufVar != null) {
                        qufVar.b(false);
                    }
                    if (!wrfVar.o0) {
                        wrfVar.Q0 = true;
                    } else {
                        wrfVar.Q0 = false;
                        wrfVar.n0 = 1;
                        os1 os1Var = wrfVar.A0;
                        if (os1Var != null) {
                            os1Var.setPosition(1);
                        }
                    }
                }
                xa xaVar = wrfVar.a;
                if (xaVar != null && xaVar.j3 != null) {
                    wrfVar.q1(true);
                    return;
                }
                return;
            case 7:
                wrfVar.q0(false);
                return;
            case 8:
                wrfVar.S0();
                return;
            case 9:
                l8f l8fVar = wrfVar.C0[1];
                if (wrfVar.n0 == 1 && l8fVar != null && l8fVar.K && (ka5Var2 = wrfVar.P0) != null && !ka5Var2.i && !ka5Var2.g && ka5Var2.m == null && l8fVar.i3.M0() >= l8fVar.j3.H.size() - 3) {
                    wrfVar.P0.f();
                    return;
                }
                return;
            case 10:
                wrfVar.U0(true);
                return;
            case 11:
                wrfVar.U0(false);
                return;
            case 12:
                wrfVar.U0(false);
                return;
            case 13:
                if (wrfVar.V.isAttachedToWindow()) {
                    if (!wrfVar.a.canScrollVertically(-1)) {
                        wrfVar.a.i3.g1(0, 0);
                    }
                    wrfVar.V.requestLayout();
                    return;
                }
                return;
            case 14:
                wrfVar.Y0 = null;
                return;
            case 15:
                wrfVar.r0();
                return;
            case 16:
                wrfVar.m1();
                return;
            case 17:
                wrfVar.V.post(new eqf(wrfVar, (byte) 13));
                return;
            case 18:
                v41.b0(wrfVar).N(fj6.M0(2131745390, null), fj6.M0(2131751028, null)).j();
                return;
            default:
                wrfVar.H0();
                return;
        }
    }
}
