package defpackage;

import android.view.View;
public final class ch2 implements tk7, ud, ne9, oe9 {
    public final byte a;
    public final zh2 b;

    public ch2(zh2 zh2Var, byte b) {
        this.a = b;
        this.b = zh2Var;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        this.b.t0(i, view);
    }

    @Override
    public final boolean d(int i, View view) {
        zh2 zh2Var = this.b;
        if (zh2Var.getParentActivity() != null) {
            df9 adapter = zh2Var.c.getAdapter();
            vh2 vh2Var = zh2Var.a;
            if (adapter == vh2Var) {
                return zh2Var.j0(vh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        zh2 zh2Var = this.b;
        switch (b) {
            case 1:
                zh2Var.z0();
                return;
            default:
                zh2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.u0(j);
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
