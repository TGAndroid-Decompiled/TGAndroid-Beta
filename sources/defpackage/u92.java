package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class u92 extends nx8 {
    public final w92 J;

    public u92(w92 w92Var, Context context, int i) {
        super(context, i, null, null);
        this.J = w92Var;
    }

    @Override
    public final void h(g00 g00Var, ActionMode actionMode) {
        if (g00Var.isFocused() && g00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                zw1.K6(menu, ((zw1) ((y92) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        i83 i83Var = y92.H1;
        ((y92) this.J.e).p0(this, z);
    }

    @Override
    public final void k(nx8 nx8Var) {
        i83 i83Var = y92.H1;
        ((y92) this.J.e).q0(nx8Var);
    }

    @Override
    public final void l(g00 g00Var) {
        ((y92) this.J.e).d.A0(g00Var, true);
    }
}
