package defpackage;

import org.telegram.ui.ActionBar.e;
public final class e87 {
    public final e a;
    public final j87 b;

    public e87(j87 j87Var, e eVar) {
        this.b = j87Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        j87 j87Var = this.b;
        z77 z77Var = j87Var.f;
        boolean z2 = false;
        if (j87Var.getNeededLayoutManager() != j87Var.getCurrentLayoutManager() && j87Var.a()) {
            if (z77Var.N0 > 0) {
                j87Var.P = true;
                j87Var.o(false);
                return;
            }
            j87Var.b.setLayoutManager(j87Var.getNeededLayoutManager());
        }
        if (z && !j87Var.a()) {
            z = false;
        }
        if (!z || z77Var.K() > 0) {
            z2 = z;
        }
        j87Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        j87 j87Var = this.b;
        g76 g76Var = j87Var.L;
        if (j87Var.b.getLayoutManager() != j87Var.d && j87Var.K) {
            bm.r(g76Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            bm.g3(g76Var, j);
        }
    }
}
