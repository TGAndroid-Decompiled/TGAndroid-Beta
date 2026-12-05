package defpackage;

import org.telegram.ui.ActionBar.e;
public final class f67 {
    public final e a;
    public final k67 b;

    public f67(k67 k67Var, e eVar) {
        this.b = k67Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        k67 k67Var = this.b;
        a67 a67Var = k67Var.f;
        boolean z2 = false;
        if (k67Var.getNeededLayoutManager() != k67Var.getCurrentLayoutManager() && k67Var.a()) {
            if (a67Var.N0 > 0) {
                k67Var.P = true;
                k67Var.o(false);
                return;
            }
            k67Var.b.setLayoutManager(k67Var.getNeededLayoutManager());
        }
        if (z && !k67Var.a()) {
            z = false;
        }
        if (!z || a67Var.K() > 0) {
            z2 = z;
        }
        k67Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        k67 k67Var = this.b;
        ka6 ka6Var = k67Var.L;
        if (k67Var.b.getLayoutManager() != k67Var.d && k67Var.K) {
            pl.r(ka6Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            pl.f3(ka6Var, j);
        }
    }
}
