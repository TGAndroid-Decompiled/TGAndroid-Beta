package defpackage;

import org.telegram.ui.ActionBar.e;
public final class a37 {
    public final e a;
    public final f37 b;

    public a37(f37 f37Var, e eVar) {
        this.b = f37Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        f37 f37Var = this.b;
        v27 v27Var = f37Var.f;
        boolean z2 = false;
        if (f37Var.getNeededLayoutManager() != f37Var.getCurrentLayoutManager() && f37Var.a()) {
            if (v27Var.N0 > 0) {
                f37Var.P = true;
                f37Var.o(false);
                return;
            }
            f37Var.b.setLayoutManager(f37Var.getNeededLayoutManager());
        }
        if (z && !f37Var.a()) {
            z = false;
        }
        if (!z || v27Var.K() > 0) {
            z2 = z;
        }
        f37Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        f37 f37Var = this.b;
        gb6 gb6Var = f37Var.L;
        if (f37Var.b.getLayoutManager() != f37Var.d && f37Var.K) {
            gl.r(gb6Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            gl.e3(gb6Var, j);
        }
    }
}
