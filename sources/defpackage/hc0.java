package defpackage;
public final class hc0 implements ud, ho2 {
    public final byte a;
    public final wc0 b;

    public hc0(wc0 wc0Var, byte b) {
        this.a = b;
        this.b = wc0Var;
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        wc0 wc0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        rc0 rc0Var = wc0Var.e0;
                        int i3 = rc0Var.f;
                        if (i3 != i && (i3 == 0 || i == 0)) {
                            rc0 a = rc0Var.a();
                            wc0Var.e0 = a;
                            wc0Var.a.b(a, true);
                            wc0Var.u0();
                        }
                        wc0Var.e0.f = i;
                    }
                } else {
                    rc0 rc0Var2 = wc0Var.e0;
                    int i4 = rc0Var2.e;
                    if (i4 != i && (i4 == 0 || i == 0)) {
                        rc0 a2 = rc0Var2.a();
                        wc0Var.e0 = a2;
                        wc0Var.a.b(a2, true);
                        wc0Var.u0();
                    }
                    wc0Var.e0.e = i;
                }
            } else {
                rc0 rc0Var3 = wc0Var.e0;
                int i5 = rc0Var3.d;
                if (i5 != i && (i5 == 0 || i == 0)) {
                    rc0 a3 = rc0Var3.a();
                    wc0Var.e0 = a3;
                    wc0Var.a.b(a3, true);
                    wc0Var.u0();
                }
                wc0Var.e0.d = i;
            }
        } else {
            rc0 rc0Var4 = wc0Var.e0;
            int i6 = rc0Var4.c;
            if (i6 != i && (i6 == 0 || i == 0)) {
                rc0 a4 = rc0Var4.a();
                wc0Var.e0 = a4;
                wc0Var.a.b(a4, true);
                wc0Var.u0();
            }
            wc0Var.e0.c = i;
        }
        ru7.e().k(ru7.w4, new Object[0]);
        wc0Var.a.invalidate();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        wc0 wc0Var = this.b;
        switch (b) {
            case 0:
                wc0Var.finishFragment();
                return;
            default:
                wc0Var.finishFragment();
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
