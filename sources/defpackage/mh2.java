package defpackage;

import android.view.View;
public final class mh2 implements ql7, vd, pf9, qf9 {
    public final byte a;
    public final ji2 b;

    public mh2(ji2 ji2Var, byte b) {
        this.a = b;
        this.b = ji2Var;
    }

    @Override
    public final boolean c(int i, View view) {
        ji2 ji2Var = this.b;
        if (ji2Var.getParentActivity() != null) {
            fg9 adapter = ji2Var.c.getAdapter();
            fi2 fi2Var = ji2Var.a;
            if (adapter == fi2Var) {
                return ji2Var.j0(fi2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        this.b.t0(i, view);
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        ji2 ji2Var = this.b;
        switch (b) {
            case 1:
                ji2Var.z0();
                return;
            default:
                ji2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.u0(j);
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
