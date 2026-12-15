package defpackage;

import org.telegram.ui.ActionBar.e;
public final class b87 {
    public final e a;
    public final g87 b;

    public b87(g87 g87Var, e eVar) {
        this.b = g87Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        g87 g87Var = this.b;
        w77 w77Var = g87Var.f;
        boolean z2 = false;
        if (g87Var.getNeededLayoutManager() != g87Var.getCurrentLayoutManager() && g87Var.a()) {
            if (w77Var.N0 > 0) {
                g87Var.P = true;
                g87Var.o(false);
                return;
            }
            g87Var.b.setLayoutManager(g87Var.getNeededLayoutManager());
        }
        if (z && !g87Var.a()) {
            z = false;
        }
        if (!z || w77Var.K() > 0) {
            z2 = z;
        }
        g87Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        g87 g87Var = this.b;
        f86 f86Var = g87Var.L;
        if (g87Var.b.getLayoutManager() != g87Var.d && g87Var.K) {
            bm.r(f86Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            bm.g3(f86Var, j);
        }
    }
}
