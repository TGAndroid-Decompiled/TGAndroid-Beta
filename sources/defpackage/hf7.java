package defpackage;

import org.telegram.ui.ActionBar.e;
public final class hf7 {
    public final e a;
    public final mf7 b;

    public hf7(mf7 mf7Var, e eVar) {
        this.b = mf7Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        mf7 mf7Var = this.b;
        cf7 cf7Var = mf7Var.f;
        boolean z2 = false;
        if (mf7Var.getNeededLayoutManager() != mf7Var.getCurrentLayoutManager() && mf7Var.a()) {
            if (cf7Var.Q0 > 0) {
                mf7Var.S = true;
                mf7Var.o(false);
                return;
            }
            mf7Var.b.setLayoutManager(mf7Var.getNeededLayoutManager());
        }
        if (z && !mf7Var.a()) {
            z = false;
        }
        if (!z || cf7Var.K() > 0) {
            z2 = z;
        }
        mf7Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        mf7 mf7Var = this.b;
        j57 j57Var = mf7Var.O;
        if (mf7Var.b.getLayoutManager() != mf7Var.d && mf7Var.N) {
            cn.r(j57Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            cn.h3(j57Var, j);
        }
    }
}
