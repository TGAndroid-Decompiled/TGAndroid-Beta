package defpackage;
public final class a3d implements Runnable {
    public final byte a;
    public final s4d b;

    public a3d(s4d s4dVar, byte b) {
        this.a = b;
        this.b = s4dVar;
    }

    @Override
    public final void run() {
        boolean z;
        e95 e95Var;
        e95 e95Var2;
        byte b = this.a;
        s4d s4dVar = this.b;
        switch (b) {
            case 0:
                s4dVar.presentFragment(new h7d());
                return;
            case 1:
                s4dVar.presentFragment(new hub());
                return;
            case 2:
                s4dVar.B0();
                return;
            case 3:
                s4dVar.C0();
                return;
            case 4:
                s4dVar.L0(false);
                return;
            case 5:
                s4dVar.m1();
                return;
            case 6:
                x6d x6dVar = s4dVar.p0;
                if (x6dVar != null && (e95Var = s4dVar.M0) != null) {
                    x6dVar.a0(e95Var);
                }
                e95 e95Var3 = s4dVar.M0;
                if (e95Var3 != null && !e95Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (s4dVar.l0 != z) {
                    s4dVar.S0(z);
                }
                if (z && s4dVar.N0) {
                    m7d m7dVar = s4dVar.o0;
                    if (m7dVar != null) {
                        m7dVar.b(false);
                    }
                    if (!s4dVar.l0) {
                        s4dVar.N0 = true;
                    } else {
                        s4dVar.N0 = false;
                        s4dVar.k0 = 1;
                        ks1 ks1Var = s4dVar.x0;
                        if (ks1Var != null) {
                            ks1Var.setPosition(1);
                        }
                    }
                }
                za zaVar = s4dVar.a;
                if (zaVar != null && zaVar.g3 != null) {
                    s4dVar.g1(true);
                    return;
                }
                return;
            case 7:
                s4dVar.i0(false);
                return;
            case 8:
                s4dVar.J0();
                return;
            case 9:
                pmc pmcVar = s4dVar.z0[1];
                if (s4dVar.k0 == 1 && pmcVar != null && pmcVar.H && (e95Var2 = s4dVar.M0) != null && !e95Var2.i && !e95Var2.g && e95Var2.m == null && pmcVar.f3.M0() >= pmcVar.g3.E.size() - 3) {
                    s4dVar.M0.f();
                    return;
                }
                return;
            case 10:
                s4dVar.L0(true);
                return;
            case 11:
                s4dVar.L0(false);
                return;
            case 12:
                s4dVar.L0(false);
                return;
            case 13:
                if (s4dVar.S.isAttachedToWindow()) {
                    if (!s4dVar.a.canScrollVertically(-1)) {
                        s4dVar.a.f3.g1(0, 0);
                    }
                    s4dVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                s4dVar.V0 = null;
                return;
            case 15:
                s4dVar.j0();
                return;
            case 16:
                s4dVar.c1();
                return;
            case 17:
                j41.b0(s4dVar).N(wi6.M0(2131745451, null), wi6.M0(2131751061, null)).j();
                return;
            case 18:
                s4dVar.S.post(new a3d(s4dVar, (byte) 13));
                return;
            default:
                s4dVar.A0();
                return;
        }
    }
}
