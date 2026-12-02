package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class l82 extends fn8 {
    public final p30 G;

    public l82(p30 p30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = p30Var;
    }

    @Override
    public final void h(oz ozVar, ActionMode actionMode) {
        if (ozVar.isFocused() && ozVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                bw1.E6(menu, ((bw1) ((o82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        j63 j63Var = o82.E1;
        ((o82) this.G.e).p0(this, z);
    }

    @Override
    public final void k(fn8 fn8Var) {
        j63 j63Var = o82.E1;
        ((o82) this.G.e).q0(fn8Var);
    }

    @Override
    public final void l(oz ozVar) {
        ((o82) this.G.e).d.A0(ozVar, true);
    }
}
