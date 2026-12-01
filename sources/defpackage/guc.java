package defpackage;
public final class guc implements Runnable {
    public final byte a;
    public final zvc b;

    public guc(zvc zvcVar, byte b) {
        this.a = b;
        this.b = zvcVar;
    }

    @Override
    public final void run() {
        boolean z;
        m55 m55Var;
        m55 m55Var2;
        byte b = this.a;
        zvc zvcVar = this.b;
        switch (b) {
            case 0:
                zvcVar.presentFragment(new oyc());
                return;
            case 1:
                zvcVar.presentFragment(new smb());
                return;
            case 2:
                zvcVar.z0();
                return;
            case 3:
                zvcVar.A0();
                return;
            case 4:
                zvcVar.J0(false);
                return;
            case 5:
                zvcVar.k1();
                return;
            case 6:
                eyc eycVar = zvcVar.p0;
                if (eycVar != null && (m55Var = zvcVar.M0) != null) {
                    eycVar.a0(m55Var);
                }
                m55 m55Var3 = zvcVar.M0;
                if (m55Var3 != null && !m55Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (zvcVar.l0 != z) {
                    zvcVar.Q0(z);
                }
                if (z && zvcVar.N0) {
                    tyc tycVar = zvcVar.o0;
                    if (tycVar != null) {
                        tycVar.b(false);
                    }
                    if (!zvcVar.l0) {
                        zvcVar.N0 = true;
                    } else {
                        zvcVar.N0 = false;
                        zvcVar.k0 = 1;
                        vr1 vr1Var = zvcVar.x0;
                        if (vr1Var != null) {
                            vr1Var.setPosition(1);
                        }
                    }
                }
                va vaVar = zvcVar.a;
                if (vaVar != null && vaVar.g3 != null) {
                    zvcVar.e1(true);
                    return;
                }
                return;
            case 7:
                zvcVar.h0(false);
                return;
            case 8:
                zvcVar.H0();
                return;
            case 9:
                qec qecVar = zvcVar.z0[1];
                if (zvcVar.k0 == 1 && qecVar != null && qecVar.H && (m55Var2 = zvcVar.M0) != null && !m55Var2.i && !m55Var2.g && m55Var2.m == null && qecVar.f3.M0() >= qecVar.g3.E.size() - 3) {
                    zvcVar.M0.e();
                    return;
                }
                return;
            case 10:
                zvcVar.J0(true);
                return;
            case 11:
                zvcVar.J0(false);
                return;
            case 12:
                zvcVar.J0(false);
                return;
            case 13:
                if (zvcVar.S.isAttachedToWindow()) {
                    if (!zvcVar.a.canScrollVertically(-1)) {
                        zvcVar.a.f3.g1(0, 0);
                    }
                    zvcVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                zvcVar.V0 = null;
                return;
            case 15:
                zvcVar.i0();
                return;
            case 16:
                zvcVar.a1();
                return;
            case 17:
                p31.b0(zvcVar).N(ue6.M0(2131745581, null), ue6.M0(2131751062, null)).j();
                return;
            case 18:
                zvcVar.S.post(new guc(zvcVar, (byte) 13));
                return;
            default:
                zvcVar.y0();
                return;
        }
    }
}
