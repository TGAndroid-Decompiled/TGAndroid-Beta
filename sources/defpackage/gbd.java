package defpackage;
public final class gbd implements Runnable {
    public final byte a;
    public final ycd b;

    public gbd(ycd ycdVar, byte b) {
        this.a = b;
        this.b = ycdVar;
    }

    @Override
    public final void run() {
        boolean z;
        pe5 pe5Var;
        pe5 pe5Var2;
        byte b = this.a;
        ycd ycdVar = this.b;
        switch (b) {
            case 0:
                ycdVar.presentFragment(new pfd());
                return;
            case 1:
                ycdVar.presentFragment(new x0c());
                return;
            case 2:
                ycdVar.I0();
                return;
            case 3:
                ycdVar.J0();
                return;
            case 4:
                ycdVar.U0(false);
                return;
            case 5:
                ycdVar.w1();
                return;
            case 6:
                dfd dfdVar = ycdVar.s0;
                if (dfdVar != null && (pe5Var = ycdVar.P0) != null) {
                    dfdVar.a0(pe5Var);
                }
                pe5 pe5Var3 = ycdVar.P0;
                if (pe5Var3 != null && !pe5Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (ycdVar.o0 != z) {
                    ycdVar.b1(z);
                }
                if (z && ycdVar.Q0) {
                    ufd ufdVar = ycdVar.r0;
                    if (ufdVar != null) {
                        ufdVar.b(false);
                    }
                    if (!ycdVar.o0) {
                        ycdVar.Q0 = true;
                    } else {
                        ycdVar.Q0 = false;
                        ycdVar.n0 = 1;
                        eu1 eu1Var = ycdVar.A0;
                        if (eu1Var != null) {
                            eu1Var.setPosition(1);
                        }
                    }
                }
                za zaVar = ycdVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    ycdVar.q1(true);
                    return;
                }
                return;
            case 7:
                ycdVar.p0(false);
                return;
            case 8:
                ycdVar.S0();
                return;
            case 9:
                ptc ptcVar = ycdVar.C0[1];
                if (ycdVar.n0 == 1 && ptcVar != null && ptcVar.K && (pe5Var2 = ycdVar.P0) != null && !pe5Var2.i && !pe5Var2.g && pe5Var2.m == null && ptcVar.i3.M0() >= ptcVar.j3.H.size() - 3) {
                    ycdVar.P0.f();
                    return;
                }
                return;
            case 10:
                ycdVar.U0(true);
                return;
            case 11:
                ycdVar.U0(false);
                return;
            case 12:
                ycdVar.U0(false);
                return;
            case 13:
                if (ycdVar.V.isAttachedToWindow()) {
                    if (!ycdVar.a.canScrollVertically(-1)) {
                        ycdVar.a.i3.g1(0, 0);
                    }
                    ycdVar.V.requestLayout();
                    return;
                }
                return;
            case 14:
                ycdVar.Y0 = null;
                return;
            case 15:
                ycdVar.q0();
                return;
            case 16:
                ycdVar.m1();
                return;
            case 17:
                ycdVar.V.post(new gbd(ycdVar, (byte) 13));
                return;
            case 18:
                b61.b0(ycdVar).N(uo6.M0(2131745423, null), uo6.M0(2131751028, null)).j();
                return;
            default:
                ycdVar.H0();
                return;
        }
    }
}
