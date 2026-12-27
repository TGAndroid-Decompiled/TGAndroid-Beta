package defpackage;
public final class rd0 implements ve, sq2 {
    public final byte a;
    public final ge0 b;

    public rd0(ge0 ge0Var, byte b) {
        this.a = b;
        this.b = ge0Var;
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        ge0 ge0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        be0 be0Var = ge0Var.h0;
                        int i3 = be0Var.f;
                        if (i3 != i && (i3 == 0 || i == 0)) {
                            be0 a = be0Var.a();
                            ge0Var.h0 = a;
                            ge0Var.a.b(a, true);
                            ge0Var.B0();
                        }
                        ge0Var.h0.f = i;
                    }
                } else {
                    be0 be0Var2 = ge0Var.h0;
                    int i4 = be0Var2.e;
                    if (i4 != i && (i4 == 0 || i == 0)) {
                        be0 a2 = be0Var2.a();
                        ge0Var.h0 = a2;
                        ge0Var.a.b(a2, true);
                        ge0Var.B0();
                    }
                    ge0Var.h0.e = i;
                }
            } else {
                be0 be0Var3 = ge0Var.h0;
                int i5 = be0Var3.d;
                if (i5 != i && (i5 == 0 || i == 0)) {
                    be0 a3 = be0Var3.a();
                    ge0Var.h0 = a3;
                    ge0Var.a.b(a3, true);
                    ge0Var.B0();
                }
                ge0Var.h0.d = i;
            }
        } else {
            be0 be0Var4 = ge0Var.h0;
            int i6 = be0Var4.c;
            if (i6 != i && (i6 == 0 || i == 0)) {
                be0 a4 = be0Var4.a();
                ge0Var.h0 = a4;
                ge0Var.a.b(a4, true);
                ge0Var.B0();
            }
            ge0Var.h0.c = i;
        }
        e38.e().k(e38.A4, new Object[0]);
        ge0Var.a.invalidate();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ge0 ge0Var = this.b;
        switch (b) {
            case 0:
                ge0Var.finishFragment();
                return;
            default:
                ge0Var.finishFragment();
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
