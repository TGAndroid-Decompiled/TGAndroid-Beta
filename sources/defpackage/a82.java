package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class a82 extends lk8 {
    public final s30 G;

    public a82(s30 s30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = s30Var;
    }

    @Override
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                zv1.E6(menu, ((zv1) ((d82) this.G.e).b.Z1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        ((d82) this.G.e).b0(this, z);
    }

    @Override
    public final void k(lk8 lk8Var) {
        ((d82) this.G.e).c0(lk8Var);
    }

    @Override
    public final void l(pz pzVar) {
        ((d82) this.G.e).b.d1(pzVar, true);
    }
}
