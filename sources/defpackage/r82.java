package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class r82 extends qq8 {
    public final t82 G;

    public r82(t82 t82Var, Context context, int i) {
        super(context, i, null, null);
        this.G = t82Var;
    }

    @Override
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                gw1.D6(menu, ((gw1) ((v82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        f73 f73Var = v82.E1;
        ((v82) this.G.e).q0(this, z);
    }

    @Override
    public final void k(qq8 qq8Var) {
        f73 f73Var = v82.E1;
        ((v82) this.G.e).r0(qq8Var);
    }

    @Override
    public final void l(a00 a00Var) {
        ((v82) this.G.e).d.A0(a00Var, true);
    }
}
