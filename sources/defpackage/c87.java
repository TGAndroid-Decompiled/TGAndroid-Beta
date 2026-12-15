package defpackage;

import org.telegram.ui.ActionBar.e;
public final class c87 {
    public final e a;
    public final h87 b;

    public c87(h87 h87Var, e eVar) {
        this.b = h87Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        h87 h87Var = this.b;
        x77 x77Var = h87Var.f;
        boolean z2 = false;
        if (h87Var.getNeededLayoutManager() != h87Var.getCurrentLayoutManager() && h87Var.a()) {
            if (x77Var.N0 > 0) {
                h87Var.P = true;
                h87Var.o(false);
                return;
            }
            h87Var.b.setLayoutManager(h87Var.getNeededLayoutManager());
        }
        if (z && !h87Var.a()) {
            z = false;
        }
        if (!z || x77Var.K() > 0) {
            z2 = z;
        }
        h87Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        h87 h87Var = this.b;
        g86 g86Var = h87Var.L;
        if (h87Var.b.getLayoutManager() != h87Var.d && h87Var.K) {
            bm.r(g86Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            bm.g3(g86Var, j);
        }
    }
}
