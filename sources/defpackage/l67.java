package defpackage;

import org.telegram.ui.ActionBar.e;
public final class l67 {
    public final e a;
    public final q67 b;

    public l67(q67 q67Var, e eVar) {
        this.b = q67Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        q67 q67Var = this.b;
        g67 g67Var = q67Var.f;
        boolean z2 = false;
        if (q67Var.getNeededLayoutManager() != q67Var.getCurrentLayoutManager() && q67Var.a()) {
            if (g67Var.N0 > 0) {
                q67Var.P = true;
                q67Var.o(false);
                return;
            }
            q67Var.b.setLayoutManager(q67Var.getNeededLayoutManager());
        }
        if (z && !q67Var.a()) {
            z = false;
        }
        if (!z || g67Var.K() > 0) {
            z2 = z;
        }
        q67Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        q67 q67Var = this.b;
        pa6 pa6Var = q67Var.L;
        if (q67Var.b.getLayoutManager() != q67Var.d && q67Var.K) {
            ul.r(pa6Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            ul.f3(pa6Var, j);
        }
    }
}
