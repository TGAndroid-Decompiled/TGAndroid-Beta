package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class l82 extends mo8 {
    public final q30 G;

    public l82(q30 q30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = q30Var;
    }

    @Override
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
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
    public final void k(mo8 mo8Var) {
        j63 j63Var = o82.E1;
        ((o82) this.G.e).q0(mo8Var);
    }

    @Override
    public final void l(pz pzVar) {
        ((o82) this.G.e).d.A0(pzVar, true);
    }
}
