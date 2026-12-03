package defpackage;

import org.telegram.ui.ActionBar.e;
public final class t57 {
    public final e a;
    public final y57 b;

    public t57(y57 y57Var, e eVar) {
        this.b = y57Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        y57 y57Var = this.b;
        o57 o57Var = y57Var.f;
        boolean z2 = false;
        if (y57Var.getNeededLayoutManager() != y57Var.getCurrentLayoutManager() && y57Var.a()) {
            if (o57Var.N0 > 0) {
                y57Var.P = true;
                y57Var.o(false);
                return;
            }
            y57Var.b.setLayoutManager(y57Var.getNeededLayoutManager());
        }
        if (z && !y57Var.a()) {
            z = false;
        }
        if (!z || o57Var.K() > 0) {
            z2 = z;
        }
        y57Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        y57 y57Var = this.b;
        pc6 pc6Var = y57Var.L;
        if (y57Var.b.getLayoutManager() != y57Var.d && y57Var.K) {
            ol.r(pc6Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            ol.e3(pc6Var, j);
        }
    }
}
