package defpackage;

import android.view.View;
public final class rj2 implements ks7, we, jn9, kn9 {
    public final byte a;
    public final ok2 b;

    public rj2(ok2 ok2Var, byte b) {
        this.a = b;
        this.b = ok2Var;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final boolean d(int i, View view) {
        ok2 ok2Var = this.b;
        if (ok2Var.getParentActivity() != null) {
            zn9 adapter = ok2Var.c.getAdapter();
            kk2 kk2Var = ok2Var.a;
            if (adapter == kk2Var) {
                return ok2Var.p0(kk2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override
    public final void run(long j) {
        this.b.B0(j);
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ok2 ok2Var = this.b;
        switch (b) {
            case 1:
                ok2Var.G0();
                return;
            default:
                ok2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
