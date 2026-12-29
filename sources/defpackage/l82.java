package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class l82 extends ds8 {
    public final n82 J;

    public l82(n82 n82Var, Context context, int i) {
        super(context, i, null, null);
        this.J = n82Var;
    }

    @Override
    public final void h(p00 p00Var, ActionMode actionMode) {
        if (p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                yv1.M6(menu, ((yv1) ((p82) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        i63 i63Var = p82.H1;
        ((p82) this.J.e).q0(this, z);
    }

    @Override
    public final void k(ds8 ds8Var) {
        i63 i63Var = p82.H1;
        ((p82) this.J.e).r0(ds8Var);
    }

    @Override
    public final void l(p00 p00Var) {
        ((p82) this.J.e).d.A0(p00Var, true);
    }
}
