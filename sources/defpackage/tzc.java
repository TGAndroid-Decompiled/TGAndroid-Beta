package defpackage;
public final class tzc implements Runnable {
    public final byte a;
    public final m1d b;

    public tzc(m1d m1dVar, byte b) {
        this.a = b;
        this.b = m1dVar;
    }

    @Override
    public final void run() {
        boolean z;
        w85 w85Var;
        w85 w85Var2;
        byte b = this.a;
        m1d m1dVar = this.b;
        switch (b) {
            case 0:
                m1dVar.presentFragment(new b4d());
                return;
            case 1:
                m1dVar.presentFragment(new bsb());
                return;
            case 2:
                m1dVar.B0();
                return;
            case 3:
                m1dVar.C0();
                return;
            case 4:
                m1dVar.L0(false);
                return;
            case 5:
                m1dVar.m1();
                return;
            case 6:
                r3d r3dVar = m1dVar.p0;
                if (r3dVar != null && (w85Var = m1dVar.M0) != null) {
                    r3dVar.a0(w85Var);
                }
                w85 w85Var3 = m1dVar.M0;
                if (w85Var3 != null && !w85Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (m1dVar.l0 != z) {
                    m1dVar.S0(z);
                }
                if (z && m1dVar.N0) {
                    g4d g4dVar = m1dVar.o0;
                    if (g4dVar != null) {
                        g4dVar.b(false);
                    }
                    if (!m1dVar.l0) {
                        m1dVar.N0 = true;
                    } else {
                        m1dVar.N0 = false;
                        m1dVar.k0 = 1;
                        rs1 rs1Var = m1dVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    }
                }
                za zaVar = m1dVar.a;
                if (zaVar != null && zaVar.h3 != null) {
                    m1dVar.g1(true);
                    return;
                }
                return;
            case 7:
                m1dVar.j0(false);
                return;
            case 8:
                m1dVar.J0();
                return;
            case 9:
                akc akcVar = m1dVar.z0[1];
                if (m1dVar.k0 == 1 && akcVar != null && akcVar.H && (w85Var2 = m1dVar.M0) != null && !w85Var2.i && !w85Var2.g && w85Var2.m == null && akcVar.g3.M0() >= akcVar.h3.E.size() - 3) {
                    m1dVar.M0.e();
                    return;
                }
                return;
            case 10:
                m1dVar.L0(true);
                return;
            case 11:
                m1dVar.L0(false);
                return;
            case 12:
                m1dVar.L0(false);
                return;
            case 13:
                if (m1dVar.S.isAttachedToWindow()) {
                    if (!m1dVar.a.canScrollVertically(-1)) {
                        m1dVar.a.g3.g1(0, 0);
                    }
                    m1dVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                m1dVar.V0 = null;
                return;
            case 15:
                m1dVar.k0();
                return;
            case 16:
                m1dVar.c1();
                return;
            case 17:
                m41.b0(m1dVar).N(ki6.M0(2131745501, null), ki6.M0(2131751064, null)).j();
                return;
            case 18:
                m1dVar.S.post(new tzc(m1dVar, (byte) 13));
                return;
            default:
                m1dVar.A0();
                return;
        }
    }
}
