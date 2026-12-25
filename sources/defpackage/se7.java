package defpackage;

import org.telegram.ui.ActionBar.e;
public final class se7 {
    public final e a;
    public final xe7 b;

    public se7(xe7 xe7Var, e eVar) {
        this.b = xe7Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        xe7 xe7Var = this.b;
        ne7 ne7Var = xe7Var.f;
        boolean z2 = false;
        if (xe7Var.getNeededLayoutManager() != xe7Var.getCurrentLayoutManager() && xe7Var.a()) {
            if (ne7Var.Q0 > 0) {
                xe7Var.S = true;
                xe7Var.o(false);
                return;
            }
            xe7Var.b.setLayoutManager(xe7Var.getNeededLayoutManager());
        }
        if (z && !xe7Var.a()) {
            z = false;
        }
        if (!z || ne7Var.K() > 0) {
            z2 = z;
        }
        xe7Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        xe7 xe7Var = this.b;
        r17 r17Var = xe7Var.O;
        if (xe7Var.b.getLayoutManager() != xe7Var.d && xe7Var.N) {
            cn.r(r17Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            cn.h3(r17Var, j);
        }
    }
}
