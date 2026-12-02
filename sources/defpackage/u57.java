package defpackage;

import org.telegram.ui.ActionBar.e;
public final class u57 {
    public final e a;
    public final z57 b;

    public u57(z57 z57Var, e eVar) {
        this.b = z57Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        z57 z57Var = this.b;
        p57 p57Var = z57Var.f;
        boolean z2 = false;
        if (z57Var.getNeededLayoutManager() != z57Var.getCurrentLayoutManager() && z57Var.a()) {
            if (p57Var.N0 > 0) {
                z57Var.P = true;
                z57Var.o(false);
                return;
            }
            z57Var.b.setLayoutManager(z57Var.getNeededLayoutManager());
        }
        if (z && !z57Var.a()) {
            z = false;
        }
        if (!z || p57Var.K() > 0) {
            z2 = z;
        }
        z57Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        z57 z57Var = this.b;
        qc6 qc6Var = z57Var.L;
        if (z57Var.b.getLayoutManager() != z57Var.d && z57Var.K) {
            ol.r(qc6Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            ol.e3(qc6Var, j);
        }
    }
}
