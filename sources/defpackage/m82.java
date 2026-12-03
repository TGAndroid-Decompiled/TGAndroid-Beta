package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class m82 extends fn8 {
    public final q30 G;

    public m82(q30 q30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = q30Var;
    }

    @Override
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                cw1.E6(menu, ((cw1) ((p82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        k63 k63Var = p82.E1;
        ((p82) this.G.e).p0(this, z);
    }

    @Override
    public final void k(fn8 fn8Var) {
        k63 k63Var = p82.E1;
        ((p82) this.G.e).q0(fn8Var);
    }

    @Override
    public final void l(pz pzVar) {
        ((p82) this.G.e).d.A0(pzVar, true);
    }
}
