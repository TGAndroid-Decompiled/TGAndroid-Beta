package defpackage;

import org.telegram.ui.ActionBar.e;
public final class p77 {
    public final e a;
    public final u77 b;

    public p77(u77 u77Var, e eVar) {
        this.b = u77Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        u77 u77Var = this.b;
        k77 k77Var = u77Var.f;
        boolean z2 = false;
        if (u77Var.getNeededLayoutManager() != u77Var.getCurrentLayoutManager() && u77Var.a()) {
            if (k77Var.N0 > 0) {
                u77Var.P = true;
                u77Var.o(false);
                return;
            }
            u77Var.b.setLayoutManager(u77Var.getNeededLayoutManager());
        }
        if (z && !u77Var.a()) {
            z = false;
        }
        if (!z || k77Var.K() > 0) {
            z2 = z;
        }
        u77Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        u77 u77Var = this.b;
        l66 l66Var = u77Var.L;
        if (u77Var.b.getLayoutManager() != u77Var.d && u77Var.K) {
            bm.r(l66Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            bm.g3(l66Var, j);
        }
    }
}
