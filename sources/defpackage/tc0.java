package defpackage;
public final class tc0 implements wd, xp2 {
    public final byte a;
    public final id0 b;

    public tc0(id0 id0Var, byte b) {
        this.a = b;
        this.b = id0Var;
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        id0 id0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        dd0 dd0Var = id0Var.h0;
                        int i3 = dd0Var.f;
                        if (i3 != i && (i3 == 0 || i == 0)) {
                            dd0 a = dd0Var.a();
                            id0Var.h0 = a;
                            id0Var.a.b(a, true);
                            id0Var.B0();
                        }
                        id0Var.h0.f = i;
                    }
                } else {
                    dd0 dd0Var2 = id0Var.h0;
                    int i4 = dd0Var2.e;
                    if (i4 != i && (i4 == 0 || i == 0)) {
                        dd0 a2 = dd0Var2.a();
                        id0Var.h0 = a2;
                        id0Var.a.b(a2, true);
                        id0Var.B0();
                    }
                    id0Var.h0.e = i;
                }
            } else {
                dd0 dd0Var3 = id0Var.h0;
                int i5 = dd0Var3.d;
                if (i5 != i && (i5 == 0 || i == 0)) {
                    dd0 a3 = dd0Var3.a();
                    id0Var.h0 = a3;
                    id0Var.a.b(a3, true);
                    id0Var.B0();
                }
                id0Var.h0.d = i;
            }
        } else {
            dd0 dd0Var4 = id0Var.h0;
            int i6 = dd0Var4.c;
            if (i6 != i && (i6 == 0 || i == 0)) {
                dd0 a4 = dd0Var4.a();
                id0Var.h0 = a4;
                id0Var.a.b(a4, true);
                id0Var.B0();
            }
            id0Var.h0.c = i;
        }
        v18.e().k(v18.w4, new Object[0]);
        id0Var.a.invalidate();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        id0 id0Var = this.b;
        switch (b) {
            case 0:
                id0Var.finishFragment();
                return;
            default:
                id0Var.finishFragment();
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
