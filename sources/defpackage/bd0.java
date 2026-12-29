package defpackage;
public final class bd0 implements re, eo2 {
    public final byte a;
    public final qd0 b;

    public bd0(qd0 qd0Var, byte b) {
        this.a = b;
        this.b = qd0Var;
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        qd0 qd0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        ld0 ld0Var = qd0Var.h0;
                        int i3 = ld0Var.f;
                        if (i3 != i && (i3 == 0 || i == 0)) {
                            ld0 a = ld0Var.a();
                            qd0Var.h0 = a;
                            qd0Var.a.b(a, true);
                            qd0Var.B0();
                        }
                        qd0Var.h0.f = i;
                    }
                } else {
                    ld0 ld0Var2 = qd0Var.h0;
                    int i4 = ld0Var2.e;
                    if (i4 != i && (i4 == 0 || i == 0)) {
                        ld0 a2 = ld0Var2.a();
                        qd0Var.h0 = a2;
                        qd0Var.a.b(a2, true);
                        qd0Var.B0();
                    }
                    qd0Var.h0.e = i;
                }
            } else {
                ld0 ld0Var3 = qd0Var.h0;
                int i5 = ld0Var3.d;
                if (i5 != i && (i5 == 0 || i == 0)) {
                    ld0 a3 = ld0Var3.a();
                    qd0Var.h0 = a3;
                    qd0Var.a.b(a3, true);
                    qd0Var.B0();
                }
                qd0Var.h0.d = i;
            }
        } else {
            ld0 ld0Var4 = qd0Var.h0;
            int i6 = ld0Var4.c;
            if (i6 != i && (i6 == 0 || i == 0)) {
                ld0 a4 = ld0Var4.a();
                qd0Var.h0 = a4;
                qd0Var.a.b(a4, true);
                qd0Var.B0();
            }
            qd0Var.h0.c = i;
        }
        ex7.e().k(ex7.A4, new Object[0]);
        qd0Var.a.invalidate();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        qd0 qd0Var = this.b;
        switch (b) {
            case 0:
                qd0Var.finishFragment();
                return;
            default:
                qd0Var.finishFragment();
                return;
        }
    }

    @Override
    public final void b() {
    }

    @Override
    public final void a(boolean z) {
    }
}
