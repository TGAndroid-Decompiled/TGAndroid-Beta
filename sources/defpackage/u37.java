package defpackage;

import org.telegram.ui.ActionBar.e;
public final class u37 {
    public final e a;
    public final z37 b;

    public u37(z37 z37Var, e eVar) {
        this.b = z37Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        z37 z37Var = this.b;
        p37 p37Var = z37Var.f;
        boolean z2 = false;
        if (z37Var.getNeededLayoutManager() != z37Var.getCurrentLayoutManager() && z37Var.a()) {
            if (p37Var.N0 > 0) {
                z37Var.P = true;
                z37Var.o(false);
                return;
            }
            z37Var.b.setLayoutManager(z37Var.getNeededLayoutManager());
        }
        if (z && !z37Var.a()) {
            z = false;
        }
        if (!z || p37Var.K() > 0) {
            z2 = z;
        }
        z37Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        z37 z37Var = this.b;
        z76 z76Var = z37Var.L;
        if (z37Var.b.getLayoutManager() != z37Var.d && z37Var.K) {
            hm.r(z76Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            hm.d3(z76Var, j);
        }
    }
}
