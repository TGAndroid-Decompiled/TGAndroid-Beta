package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class ra2 extends az8 {
    public final ta2 J;

    public ra2(ta2 ta2Var, Context context, int i) {
        super(context, i, null, null);
        this.J = ta2Var;
    }

    @Override
    public final void h(g10 g10Var, ActionMode actionMode) {
        if (g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                yx1.L6(menu, ((yx1) ((va2) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        m93 m93Var = va2.H1;
        ((va2) this.J.e).p0(this, z);
    }

    @Override
    public final void k(az8 az8Var) {
        m93 m93Var = va2.H1;
        ((va2) this.J.e).q0(az8Var);
    }

    @Override
    public final void l(g10 g10Var) {
        ((va2) this.J.e).d.A0(g10Var, true);
    }
}
