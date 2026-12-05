package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class fo8 extends mo8 {
    public final ho8 G;

    public fo8(ho8 ho8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = ho8Var;
    }

    @Override
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                bw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(mo8 mo8Var) {
        this.G.d.p0(mo8Var);
    }
}
