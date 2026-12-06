package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class q82 extends to8 {
    public final v30 G;

    public q82(v30 v30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = v30Var;
    }

    @Override
    public final void h(uz uzVar, ActionMode actionMode) {
        if (uzVar.isFocused() && uzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                gw1.E6(menu, ((gw1) ((t82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        n63 n63Var = t82.E1;
        ((t82) this.G.e).p0(this, z);
    }

    @Override
    public final void k(to8 to8Var) {
        n63 n63Var = t82.E1;
        ((t82) this.G.e).q0(to8Var);
    }

    @Override
    public final void l(uz uzVar) {
        ((t82) this.G.e).d.A0(uzVar, true);
    }
}
