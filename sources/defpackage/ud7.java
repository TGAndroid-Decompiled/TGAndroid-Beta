package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ud7 {
    public final e a;
    public final zd7 b;

    public ud7(zd7 zd7Var, e eVar) {
        this.b = zd7Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        zd7 zd7Var = this.b;
        pd7 pd7Var = zd7Var.f;
        boolean z2 = false;
        if (zd7Var.getNeededLayoutManager() != zd7Var.getCurrentLayoutManager() && zd7Var.a()) {
            if (pd7Var.Q0 > 0) {
                zd7Var.S = true;
                zd7Var.o(false);
                return;
            }
            zd7Var.b.setLayoutManager(zd7Var.getNeededLayoutManager());
        }
        if (z && !zd7Var.a()) {
            z = false;
        }
        if (!z || pd7Var.K() > 0) {
            z2 = z;
        }
        zd7Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        zd7 zd7Var = this.b;
        nd6 nd6Var = zd7Var.O;
        if (zd7Var.b.getLayoutManager() != zd7Var.d && zd7Var.N) {
            cm.r(nd6Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            cm.g3(nd6Var, j);
        }
    }
}
