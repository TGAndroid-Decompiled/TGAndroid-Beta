package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class im8 extends pm8 {
    public final km8 G;

    public im8(km8 km8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = km8Var;
    }

    @Override
    public final void h(bz bzVar, ActionMode actionMode) {
        if (bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                ov1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(pm8 pm8Var) {
        this.G.d.p0(pm8Var);
    }
}
