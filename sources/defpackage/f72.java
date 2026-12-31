package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class f72 extends in8 {
    public final st J;

    public f72(st stVar, Context context, int i) {
        super(context, i, null, null);
        this.J = stVar;
    }

    @Override
    public final void h(l00 l00Var, ActionMode actionMode) {
        if (l00Var.isFocused() && l00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                wu1.M6(menu, ((wu1) ((i72) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        t43 t43Var = i72.H1;
        ((i72) this.J.e).p0(this, z);
    }

    @Override
    public final void k(in8 in8Var) {
        t43 t43Var = i72.H1;
        ((i72) this.J.e).q0(in8Var);
    }

    @Override
    public final void l(l00 l00Var) {
        ((i72) this.J.e).d.z0(l00Var, true);
    }
}
