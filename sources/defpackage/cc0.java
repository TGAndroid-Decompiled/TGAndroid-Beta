package defpackage;
public final class cc0 implements td, co2 {
    public final byte a;
    public final rc0 b;

    public cc0(rc0 rc0Var, byte b) {
        this.a = b;
        this.b = rc0Var;
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        rc0 rc0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        mc0 mc0Var = rc0Var.Z;
                        int i3 = mc0Var.f;
                        if (i3 != i && (i3 == 0 || i == 0)) {
                            mc0 a = mc0Var.a();
                            rc0Var.Z = a;
                            rc0Var.a.b(a, true);
                            rc0Var.s0();
                        }
                        rc0Var.Z.f = i;
                    }
                } else {
                    mc0 mc0Var2 = rc0Var.Z;
                    int i4 = mc0Var2.e;
                    if (i4 != i && (i4 == 0 || i == 0)) {
                        mc0 a2 = mc0Var2.a();
                        rc0Var.Z = a2;
                        rc0Var.a.b(a2, true);
                        rc0Var.s0();
                    }
                    rc0Var.Z.e = i;
                }
            } else {
                mc0 mc0Var3 = rc0Var.Z;
                int i5 = mc0Var3.d;
                if (i5 != i && (i5 == 0 || i == 0)) {
                    mc0 a3 = mc0Var3.a();
                    rc0Var.Z = a3;
                    rc0Var.a.b(a3, true);
                    rc0Var.s0();
                }
                rc0Var.Z.d = i;
            }
        } else {
            mc0 mc0Var4 = rc0Var.Z;
            int i6 = mc0Var4.c;
            if (i6 != i && (i6 == 0 || i == 0)) {
                mc0 a4 = mc0Var4.a();
                rc0Var.Z = a4;
                rc0Var.a.b(a4, true);
                rc0Var.s0();
            }
            rc0Var.Z.c = i;
        }
        yt7.e().k(yt7.w4, new Object[0]);
        rc0Var.a.invalidate();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        rc0 rc0Var = this.b;
        switch (b) {
            case 0:
                rc0Var.finishFragment();
                return;
            default:
                rc0Var.finishFragment();
                return;
        }
    }

    @Override
    public final void a(boolean z) {
    }

    @Override
    public final void b() {
    }
}
