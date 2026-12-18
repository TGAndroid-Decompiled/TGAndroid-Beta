package defpackage;
public final class dad implements Runnable {
    public final byte a;
    public final vbd b;

    public dad(vbd vbdVar, byte b) {
        this.a = b;
        this.b = vbdVar;
    }

    @Override
    public final void run() {
        boolean z;
        kd5 kd5Var;
        kd5 kd5Var2;
        byte b = this.a;
        vbd vbdVar = this.b;
        switch (b) {
            case 0:
                vbdVar.presentFragment(new jed());
                return;
            case 1:
                vbdVar.presentFragment(new c0c());
                return;
            case 2:
                vbdVar.I0();
                return;
            case 3:
                vbdVar.J0();
                return;
            case 4:
                vbdVar.S0(false);
                return;
            case 5:
                vbdVar.t1();
                return;
            case 6:
                zdd zddVar = vbdVar.s0;
                if (zddVar != null && (kd5Var = vbdVar.P0) != null) {
                    zddVar.a0(kd5Var);
                }
                kd5 kd5Var3 = vbdVar.P0;
                if (kd5Var3 != null && !kd5Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (vbdVar.o0 != z) {
                    vbdVar.Z0(z);
                }
                if (z && vbdVar.Q0) {
                    ped pedVar = vbdVar.r0;
                    if (pedVar != null) {
                        pedVar.b(false);
                    }
                    if (!vbdVar.o0) {
                        vbdVar.Q0 = true;
                    } else {
                        vbdVar.Q0 = false;
                        vbdVar.n0 = 1;
                        jt1 jt1Var = vbdVar.A0;
                        if (jt1Var != null) {
                            jt1Var.setPosition(1);
                        }
                    }
                }
                za zaVar = vbdVar.a;
                if (zaVar != null && zaVar.k3 != null) {
                    vbdVar.n1(true);
                    return;
                }
                return;
            case 7:
                vbdVar.p0(false);
                return;
            case 8:
                vbdVar.Q0();
                return;
            case 9:
                qsc qscVar = vbdVar.C0[1];
                if (vbdVar.n0 == 1 && qscVar != null && qscVar.K && (kd5Var2 = vbdVar.P0) != null && !kd5Var2.i && !kd5Var2.g && kd5Var2.m == null && qscVar.j3.M0() >= qscVar.k3.H.size() - 3) {
                    vbdVar.P0.e();
                    return;
                }
                return;
            case 10:
                vbdVar.S0(true);
                return;
            case 11:
                vbdVar.S0(false);
                return;
            case 12:
                vbdVar.S0(false);
                return;
            case 13:
                if (vbdVar.V.isAttachedToWindow()) {
                    if (!vbdVar.a.canScrollVertically(-1)) {
                        vbdVar.a.j3.g1(0, 0);
                    }
                    vbdVar.V.requestLayout();
                    return;
                }
                return;
            case 14:
                vbdVar.Y0 = null;
                return;
            case 15:
                vbdVar.q0();
                return;
            case 16:
                vbdVar.j1();
                return;
            case 17:
                d51.b0(vbdVar).N(on6.M0(2131745465, null), on6.M0(2131751064, null)).j();
                return;
            case 18:
                vbdVar.V.post(new dad(vbdVar, (byte) 13));
                return;
            default:
                vbdVar.H0();
                return;
        }
    }
}
