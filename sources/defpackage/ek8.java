package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class ek8 extends lk8 {
    public final gk8 G;

    public ek8(gk8 gk8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = gk8Var;
    }

    @Override
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                zv1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(lk8 lk8Var) {
        this.G.d.p0(lk8Var);
    }
}
