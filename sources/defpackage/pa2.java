package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class pa2 extends ay8 {
    public final ra2 J;

    public pa2(ra2 ra2Var, Context context, int i) {
        super(context, i, null, null);
        this.J = ra2Var;
    }

    @Override
    public final void h(g10 g10Var, ActionMode actionMode) {
        if (g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                wx1.L6(menu, ((wx1) ((ta2) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        k93 k93Var = ta2.H1;
        ((ta2) this.J.e).p0(this, z);
    }

    @Override
    public final void k(ay8 ay8Var) {
        k93 k93Var = ta2.H1;
        ((ta2) this.J.e).q0(ay8Var);
    }

    @Override
    public final void l(g10 g10Var) {
        ((ta2) this.J.e).d.A0(g10Var, true);
    }
}
