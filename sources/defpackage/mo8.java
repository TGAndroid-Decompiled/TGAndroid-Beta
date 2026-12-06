package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class mo8 extends to8 {
    public final oo8 G;

    public mo8(oo8 oo8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = oo8Var;
    }

    @Override
    public final void h(uz uzVar, ActionMode actionMode) {
        if (uzVar.isFocused() && uzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                gw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(to8 to8Var) {
        this.G.d.p0(to8Var);
    }
}
