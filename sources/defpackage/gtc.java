package defpackage;
public final class gtc implements Runnable {
    public final byte a;
    public final zuc b;

    public gtc(zuc zucVar, byte b) {
        this.a = b;
        this.b = zucVar;
    }

    @Override
    public final void run() {
        boolean z;
        p45 p45Var;
        p45 p45Var2;
        byte b = this.a;
        zuc zucVar = this.b;
        switch (b) {
            case 0:
                zucVar.presentFragment(new nxc());
                return;
            case 1:
                zucVar.presentFragment(new qlb());
                return;
            case 2:
                zucVar.z0();
                return;
            case 3:
                zucVar.A0();
                return;
            case 4:
                zucVar.J0(false);
                return;
            case 5:
                zucVar.k1();
                return;
            case 6:
                dxc dxcVar = zucVar.p0;
                if (dxcVar != null && (p45Var = zucVar.M0) != null) {
                    dxcVar.a0(p45Var);
                }
                p45 p45Var3 = zucVar.M0;
                if (p45Var3 != null && !p45Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (zucVar.l0 != z) {
                    zucVar.Q0(z);
                }
                if (z && zucVar.N0) {
                    sxc sxcVar = zucVar.o0;
                    if (sxcVar != null) {
                        sxcVar.b(false);
                    }
                    if (!zucVar.l0) {
                        zucVar.N0 = true;
                    } else {
                        zucVar.N0 = false;
                        zucVar.k0 = 1;
                        kr1 kr1Var = zucVar.x0;
                        if (kr1Var != null) {
                            kr1Var.setPosition(1);
                        }
                    }
                }
                wa waVar = zucVar.a;
                if (waVar != null && waVar.g3 != null) {
                    zucVar.e1(true);
                    return;
                }
                return;
            case 7:
                zucVar.h0(false);
                return;
            case 8:
                zucVar.H0();
                return;
            case 9:
                odc odcVar = zucVar.z0[1];
                if (zucVar.k0 == 1 && odcVar != null && odcVar.H && (p45Var2 = zucVar.M0) != null && !p45Var2.i && !p45Var2.g && p45Var2.m == null && odcVar.f3.M0() >= odcVar.g3.E.size() - 3) {
                    zucVar.M0.e();
                    return;
                }
                return;
            case 10:
                zucVar.J0(true);
                return;
            case 11:
                zucVar.J0(false);
                return;
            case 12:
                zucVar.J0(false);
                return;
            case 13:
                if (zucVar.S.isAttachedToWindow()) {
                    if (!zucVar.a.canScrollVertically(-1)) {
                        zucVar.a.f3.g1(0, 0);
                    }
                    zucVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                zucVar.V0 = null;
                return;
            case 15:
                zucVar.i0();
                return;
            case 16:
                zucVar.a1();
                return;
            case 17:
                e31.b0(zucVar).N(xd6.M0(2131745581, null), xd6.M0(2131751062, null)).j();
                return;
            case 18:
                zucVar.S.post(new gtc(zucVar, (byte) 13));
                return;
            default:
                zucVar.y0();
                return;
        }
    }
}
