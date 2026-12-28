package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class k82 extends lq8 {
    public final m82 J;

    public k82(m82 m82Var, Context context, int i) {
        super(context, i, null, null);
        this.J = m82Var;
    }

    @Override
    public final void h(p00 p00Var, ActionMode actionMode) {
        if (p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                yv1.M6(menu, ((yv1) ((o82) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        h63 h63Var = o82.H1;
        ((o82) this.J.e).q0(this, z);
    }

    @Override
    public final void k(lq8 lq8Var) {
        h63 h63Var = o82.H1;
        ((o82) this.J.e).r0(lq8Var);
    }

    @Override
    public final void l(p00 p00Var) {
        ((o82) this.J.e).d.A0(p00Var, true);
    }
}
