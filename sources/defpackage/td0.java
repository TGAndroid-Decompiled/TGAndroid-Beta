package defpackage;
public final class td0 implements we, yq2 {
    public final byte a;
    public final ie0 b;

    public td0(ie0 ie0Var, byte b) {
        this.a = b;
        this.b = ie0Var;
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        ie0 ie0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        de0 de0Var = ie0Var.h0;
                        int i3 = de0Var.f;
                        if (i3 != i && (i3 == 0 || i == 0)) {
                            de0 a = de0Var.a();
                            ie0Var.h0 = a;
                            ie0Var.a.b(a, true);
                            ie0Var.B0();
                        }
                        ie0Var.h0.f = i;
                    }
                } else {
                    de0 de0Var2 = ie0Var.h0;
                    int i4 = de0Var2.e;
                    if (i4 != i && (i4 == 0 || i == 0)) {
                        de0 a2 = de0Var2.a();
                        ie0Var.h0 = a2;
                        ie0Var.a.b(a2, true);
                        ie0Var.B0();
                    }
                    ie0Var.h0.e = i;
                }
            } else {
                de0 de0Var3 = ie0Var.h0;
                int i5 = de0Var3.d;
                if (i5 != i && (i5 == 0 || i == 0)) {
                    de0 a3 = de0Var3.a();
                    ie0Var.h0 = a3;
                    ie0Var.a.b(a3, true);
                    ie0Var.B0();
                }
                ie0Var.h0.d = i;
            }
        } else {
            de0 de0Var4 = ie0Var.h0;
            int i6 = de0Var4.c;
            if (i6 != i && (i6 == 0 || i == 0)) {
                de0 a4 = de0Var4.a();
                ie0Var.h0 = a4;
                ie0Var.a.b(a4, true);
                ie0Var.B0();
            }
            ie0Var.h0.c = i;
        }
        v28.e().k(v28.A4, new Object[0]);
        ie0Var.a.invalidate();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ie0 ie0Var = this.b;
        switch (b) {
            case 0:
                ie0Var.finishFragment();
                return;
            default:
                ie0Var.finishFragment();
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
