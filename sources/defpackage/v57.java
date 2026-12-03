package defpackage;

import org.telegram.ui.ActionBar.e;
public final class v57 {
    public final e a;
    public final a67 b;

    public v57(a67 a67Var, e eVar) {
        this.b = a67Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        a67 a67Var = this.b;
        q57 q57Var = a67Var.f;
        boolean z2 = false;
        if (a67Var.getNeededLayoutManager() != a67Var.getCurrentLayoutManager() && a67Var.a()) {
            if (q57Var.N0 > 0) {
                a67Var.P = true;
                a67Var.o(false);
                return;
            }
            a67Var.b.setLayoutManager(a67Var.getNeededLayoutManager());
        }
        if (z && !a67Var.a()) {
            z = false;
        }
        if (!z || q57Var.K() > 0) {
            z2 = z;
        }
        a67Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        a67 a67Var = this.b;
        rc6 rc6Var = a67Var.L;
        if (a67Var.b.getLayoutManager() != a67Var.d && a67Var.K) {
            pl.r(rc6Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            pl.f3(rc6Var, j);
        }
    }
}
