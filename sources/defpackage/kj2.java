package defpackage;

import android.view.View;
public final class kj2 implements us7, ve, do9, eo9 {
    public final byte a;
    public final hk2 b;

    public kj2(hk2 hk2Var, byte b) {
        this.a = b;
        this.b = hk2Var;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override
    public final boolean e(int i, View view) {
        hk2 hk2Var = this.b;
        if (hk2Var.getParentActivity() != null) {
            to9 adapter = hk2Var.c.getAdapter();
            dk2 dk2Var = hk2Var.a;
            if (adapter == dk2Var) {
                return hk2Var.q0(dk2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        hk2 hk2Var = this.b;
        switch (b) {
            case 1:
                hk2Var.G0();
                return;
            default:
                hk2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.B0(j);
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
