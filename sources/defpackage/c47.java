package defpackage;

import org.telegram.ui.ActionBar.e;
public final class c47 {
    public final e a;
    public final h47 b;

    public c47(h47 h47Var, e eVar) {
        this.b = h47Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        h47 h47Var = this.b;
        x37 x37Var = h47Var.f;
        boolean z2 = false;
        if (h47Var.getNeededLayoutManager() != h47Var.getCurrentLayoutManager() && h47Var.a()) {
            if (x37Var.N0 > 0) {
                h47Var.P = true;
                h47Var.o(false);
                return;
            }
            h47Var.b.setLayoutManager(h47Var.getNeededLayoutManager());
        }
        if (z && !h47Var.a()) {
            z = false;
        }
        if (!z || x37Var.K() > 0) {
            z2 = z;
        }
        h47Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        h47 h47Var = this.b;
        hb6 hb6Var = h47Var.L;
        if (h47Var.b.getLayoutManager() != h47Var.d && h47Var.K) {
            hl.r(hb6Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            hl.e3(hb6Var, j);
        }
    }
}
