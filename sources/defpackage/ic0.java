package defpackage;
public final class ic0 implements vd, to2 {
    public final byte a;
    public final xc0 b;

    public ic0(xc0 xc0Var, byte b) {
        this.a = b;
        this.b = xc0Var;
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        xc0 xc0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        sc0 sc0Var = xc0Var.e0;
                        int i3 = sc0Var.f;
                        if (i3 != i && (i3 == 0 || i == 0)) {
                            sc0 a = sc0Var.a();
                            xc0Var.e0 = a;
                            xc0Var.a.b(a, true);
                            xc0Var.u0();
                        }
                        xc0Var.e0.f = i;
                    }
                } else {
                    sc0 sc0Var2 = xc0Var.e0;
                    int i4 = sc0Var2.e;
                    if (i4 != i && (i4 == 0 || i == 0)) {
                        sc0 a2 = sc0Var2.a();
                        xc0Var.e0 = a2;
                        xc0Var.a.b(a2, true);
                        xc0Var.u0();
                    }
                    xc0Var.e0.e = i;
                }
            } else {
                sc0 sc0Var3 = xc0Var.e0;
                int i5 = sc0Var3.d;
                if (i5 != i && (i5 == 0 || i == 0)) {
                    sc0 a3 = sc0Var3.a();
                    xc0Var.e0 = a3;
                    xc0Var.a.b(a3, true);
                    xc0Var.u0();
                }
                xc0Var.e0.d = i;
            }
        } else {
            sc0 sc0Var4 = xc0Var.e0;
            int i6 = sc0Var4.c;
            if (i6 != i && (i6 == 0 || i == 0)) {
                sc0 a4 = sc0Var4.a();
                xc0Var.e0 = a4;
                xc0Var.a.b(a4, true);
                xc0Var.u0();
            }
            xc0Var.e0.c = i;
        }
        uv7.e().k(uv7.w4, new Object[0]);
        xc0Var.a.invalidate();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        xc0 xc0Var = this.b;
        switch (b) {
            case 0:
                xc0Var.finishFragment();
                return;
            default:
                xc0Var.finishFragment();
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
