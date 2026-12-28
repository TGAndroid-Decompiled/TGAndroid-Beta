package defpackage;
public final class kmf implements Runnable {
    public final byte a;
    public final cof b;

    public kmf(cof cofVar, byte b) {
        this.a = b;
        this.b = cofVar;
    }

    @Override
    public final void run() {
        boolean z;
        ja5 ja5Var;
        ja5 ja5Var2;
        byte b = this.a;
        cof cofVar = this.b;
        switch (b) {
            case 0:
                cofVar.presentFragment(new sqf());
                return;
            case 1:
                cofVar.presentFragment(new ade());
                return;
            case 2:
                cofVar.I0();
                return;
            case 3:
                cofVar.J0();
                return;
            case 4:
                cofVar.U0(false);
                return;
            case 5:
                cofVar.w1();
                return;
            case 6:
                hqf hqfVar = cofVar.s0;
                if (hqfVar != null && (ja5Var = cofVar.P0) != null) {
                    hqfVar.a0(ja5Var);
                }
                ja5 ja5Var3 = cofVar.P0;
                if (ja5Var3 != null && !ja5Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (cofVar.o0 != z) {
                    cofVar.b1(z);
                }
                if (z && cofVar.Q0) {
                    xqf xqfVar = cofVar.r0;
                    if (xqfVar != null) {
                        xqfVar.b(false);
                    }
                    if (!cofVar.o0) {
                        cofVar.Q0 = true;
                    } else {
                        cofVar.Q0 = false;
                        cofVar.n0 = 1;
                        ms1 ms1Var = cofVar.A0;
                        if (ms1Var != null) {
                            ms1Var.setPosition(1);
                        }
                    }
                }
                xa xaVar = cofVar.a;
                if (xaVar != null && xaVar.j3 != null) {
                    cofVar.q1(true);
                    return;
                }
                return;
            case 7:
                cofVar.q0(false);
                return;
            case 8:
                cofVar.S0();
                return;
            case 9:
                t4f t4fVar = cofVar.C0[1];
                if (cofVar.n0 == 1 && t4fVar != null && t4fVar.K && (ja5Var2 = cofVar.P0) != null && !ja5Var2.i && !ja5Var2.g && ja5Var2.m == null && t4fVar.i3.M0() >= t4fVar.j3.H.size() - 3) {
                    cofVar.P0.f();
                    return;
                }
                return;
            case 10:
                cofVar.U0(true);
                return;
            case 11:
                cofVar.U0(false);
                return;
            case 12:
                cofVar.U0(false);
                return;
            case 13:
                if (cofVar.V.isAttachedToWindow()) {
                    if (!cofVar.a.canScrollVertically(-1)) {
                        cofVar.a.i3.g1(0, 0);
                    }
                    cofVar.V.requestLayout();
                    return;
                }
                return;
            case 14:
                cofVar.Y0 = null;
                return;
            case 15:
                cofVar.r0();
                return;
            case 16:
                cofVar.m1();
                return;
            case 17:
                cofVar.V.post(new kmf(cofVar, (byte) 13));
                return;
            case 18:
                u41.b0(cofVar).N(ki6.M0(2131745423, null), ki6.M0(2131751028, null)).j();
                return;
            default:
                cofVar.H0();
                return;
        }
    }
}
