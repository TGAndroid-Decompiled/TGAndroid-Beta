package defpackage;
public final class gzc implements Runnable {
    public final byte a;
    public final z0d b;

    public gzc(z0d z0dVar, byte b) {
        this.a = b;
        this.b = z0dVar;
    }

    @Override
    public final void run() {
        boolean z;
        r85 r85Var;
        r85 r85Var2;
        byte b = this.a;
        z0d z0dVar = this.b;
        switch (b) {
            case 0:
                z0dVar.presentFragment(new n3d());
                return;
            case 1:
                z0dVar.presentFragment(new nrb());
                return;
            case 2:
                z0dVar.B0();
                return;
            case 3:
                z0dVar.C0();
                return;
            case 4:
                z0dVar.L0(false);
                return;
            case 5:
                z0dVar.m1();
                return;
            case 6:
                e3d e3dVar = z0dVar.p0;
                if (e3dVar != null && (r85Var = z0dVar.M0) != null) {
                    e3dVar.a0(r85Var);
                }
                r85 r85Var3 = z0dVar.M0;
                if (r85Var3 != null && !r85Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z0dVar.l0 != z) {
                    z0dVar.S0(z);
                }
                if (z && z0dVar.N0) {
                    s3d s3dVar = z0dVar.o0;
                    if (s3dVar != null) {
                        s3dVar.b(false);
                    }
                    if (!z0dVar.l0) {
                        z0dVar.N0 = true;
                    } else {
                        z0dVar.N0 = false;
                        z0dVar.k0 = 1;
                        rs1 rs1Var = z0dVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    }
                }
                za zaVar = z0dVar.a;
                if (zaVar != null && zaVar.h3 != null) {
                    z0dVar.g1(true);
                    return;
                }
                return;
            case 7:
                z0dVar.j0(false);
                return;
            case 8:
                z0dVar.J0();
                return;
            case 9:
                pjc pjcVar = z0dVar.z0[1];
                if (z0dVar.k0 == 1 && pjcVar != null && pjcVar.H && (r85Var2 = z0dVar.M0) != null && !r85Var2.i && !r85Var2.g && r85Var2.m == null && pjcVar.g3.M0() >= pjcVar.h3.E.size() - 3) {
                    z0dVar.M0.e();
                    return;
                }
                return;
            case 10:
                z0dVar.L0(true);
                return;
            case 11:
                z0dVar.L0(false);
                return;
            case 12:
                z0dVar.L0(false);
                return;
            case 13:
                if (z0dVar.S.isAttachedToWindow()) {
                    if (!z0dVar.a.canScrollVertically(-1)) {
                        z0dVar.a.g3.g1(0, 0);
                    }
                    z0dVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                z0dVar.V0 = null;
                return;
            case 15:
                z0dVar.k0();
                return;
            case 16:
                z0dVar.c1();
                return;
            case 17:
                m41.b0(z0dVar).N(fi6.M0(2131745501, null), fi6.M0(2131751064, null)).j();
                return;
            case 18:
                z0dVar.S.post(new gzc(z0dVar, (byte) 13));
                return;
            default:
                z0dVar.A0();
                return;
        }
    }
}
