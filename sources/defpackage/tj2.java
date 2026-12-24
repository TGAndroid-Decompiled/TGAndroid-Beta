package defpackage;

import android.view.View;
public final class tj2 implements ys7, we, jo9, ko9 {
    public final byte a;
    public final qk2 b;

    public tj2(qk2 qk2Var, byte b) {
        this.a = b;
        this.b = qk2Var;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final boolean d(int i, View view) {
        qk2 qk2Var = this.b;
        if (qk2Var.getParentActivity() != null) {
            zo9 adapter = qk2Var.c.getAdapter();
            mk2 mk2Var = qk2Var.a;
            if (adapter == mk2Var) {
                return qk2Var.p0(mk2Var.E(i), false, view);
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
        qk2 qk2Var = this.b;
        switch (b) {
            case 1:
                qk2Var.G0();
                return;
            default:
                qk2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
