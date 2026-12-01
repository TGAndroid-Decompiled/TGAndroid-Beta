package defpackage;

import org.telegram.ui.ActionBar.e;
public final class a57 {
    public final e a;
    public final f57 b;

    public a57(f57 f57Var, e eVar) {
        this.b = f57Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        f57 f57Var = this.b;
        v47 v47Var = f57Var.f;
        boolean z2 = false;
        if (f57Var.getNeededLayoutManager() != f57Var.getCurrentLayoutManager() && f57Var.a()) {
            if (v47Var.N0 > 0) {
                f57Var.P = true;
                f57Var.o(false);
                return;
            }
            f57Var.b.setLayoutManager(f57Var.getNeededLayoutManager());
        }
        if (z && !f57Var.a()) {
            z = false;
        }
        if (!z || v47Var.K() > 0) {
            z2 = z;
        }
        f57Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        f57 f57Var = this.b;
        f96 f96Var = f57Var.L;
        if (f57Var.b.getLayoutManager() != f57Var.d && f57Var.K) {
            gl.r(f96Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            gl.e3(f96Var, j);
        }
    }
}
