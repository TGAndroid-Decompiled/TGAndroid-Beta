package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class ka2 extends vy8 {
    public final ma2 J;

    public ka2(ma2 ma2Var, Context context, int i) {
        super(context, i, null, null);
        this.J = ma2Var;
    }

    @Override
    public final void h(e10 e10Var, ActionMode actionMode) {
        if (e10Var.isFocused() && e10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                rx1.M6(menu, ((rx1) ((oa2) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        d93 d93Var = oa2.H1;
        ((oa2) this.J.e).q0(this, z);
    }

    @Override
    public final void k(vy8 vy8Var) {
        d93 d93Var = oa2.H1;
        ((oa2) this.J.e).r0(vy8Var);
    }

    @Override
    public final void l(e10 e10Var) {
        ((oa2) this.J.e).d.A0(e10Var, true);
    }
}
