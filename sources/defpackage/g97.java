package defpackage;

import org.telegram.ui.ActionBar.e;
public final class g97 {
    public final e a;
    public final l97 b;

    public g97(l97 l97Var, e eVar) {
        this.b = l97Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        l97 l97Var = this.b;
        b97 b97Var = l97Var.f;
        boolean z2 = false;
        if (l97Var.getNeededLayoutManager() != l97Var.getCurrentLayoutManager() && l97Var.a()) {
            if (b97Var.N0 > 0) {
                l97Var.P = true;
                l97Var.o(false);
                return;
            }
            l97Var.b.setLayoutManager(l97Var.getNeededLayoutManager());
        }
        if (z && !l97Var.a()) {
            z = false;
        }
        if (!z || b97Var.K() > 0) {
            z2 = z;
        }
        l97Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        l97 l97Var = this.b;
        v86 v86Var = l97Var.L;
        if (l97Var.b.getLayoutManager() != l97Var.d && l97Var.K) {
            bm.r(v86Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            bm.h3(v86Var, j);
        }
    }
}
