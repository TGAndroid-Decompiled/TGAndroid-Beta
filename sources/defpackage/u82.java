package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class u82 extends aq8 {
    public final a40 G;

    public u82(a40 a40Var, Context context, int i) {
        super(context, i, null, null);
        this.G = a40Var;
    }

    @Override
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                kw1.E6(menu, ((kw1) ((x82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        t63 t63Var = x82.E1;
        ((x82) this.G.e).p0(this, z);
    }

    @Override
    public final void k(aq8 aq8Var) {
        t63 t63Var = x82.E1;
        ((x82) this.G.e).q0(aq8Var);
    }

    @Override
    public final void l(a00 a00Var) {
        ((x82) this.G.e).d.A0(a00Var, true);
    }
}
