package defpackage;

import org.telegram.ui.ActionBar.e;
public final class d77 {
    public final e a;
    public final i77 b;

    public d77(i77 i77Var, e eVar) {
        this.b = i77Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        i77 i77Var = this.b;
        y67 y67Var = i77Var.f;
        boolean z2 = false;
        if (i77Var.getNeededLayoutManager() != i77Var.getCurrentLayoutManager() && i77Var.a()) {
            if (y67Var.N0 > 0) {
                i77Var.P = true;
                i77Var.o(false);
                return;
            }
            i77Var.b.setLayoutManager(i77Var.getNeededLayoutManager());
        }
        if (z && !i77Var.a()) {
            z = false;
        }
        if (!z || y67Var.K() > 0) {
            z2 = z;
        }
        i77Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        i77 i77Var = this.b;
        s76 s76Var = i77Var.L;
        if (i77Var.b.getLayoutManager() != i77Var.d && i77Var.K) {
            am.r(s76Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            am.g3(s76Var, j);
        }
    }
}
