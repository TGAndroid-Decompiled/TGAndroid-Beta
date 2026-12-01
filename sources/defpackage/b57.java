package defpackage;

import org.telegram.ui.ActionBar.e;
public final class b57 {
    public final e a;
    public final g57 b;

    public b57(g57 g57Var, e eVar) {
        this.b = g57Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        g57 g57Var = this.b;
        w47 w47Var = g57Var.f;
        boolean z2 = false;
        if (g57Var.getNeededLayoutManager() != g57Var.getCurrentLayoutManager() && g57Var.a()) {
            if (w47Var.N0 > 0) {
                g57Var.P = true;
                g57Var.o(false);
                return;
            }
            g57Var.b.setLayoutManager(g57Var.getNeededLayoutManager());
        }
        if (z && !g57Var.a()) {
            z = false;
        }
        if (!z || w47Var.K() > 0) {
            z2 = z;
        }
        g57Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        g57 g57Var = this.b;
        ac6 ac6Var = g57Var.L;
        if (g57Var.b.getLayoutManager() != g57Var.d && g57Var.K) {
            gl.r(ac6Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            gl.e3(ac6Var, j);
        }
    }
}
