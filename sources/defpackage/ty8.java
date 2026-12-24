package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class ty8 extends az8 {
    public final vy8 J;

    public ty8(vy8 vy8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = vy8Var;
    }

    @Override
    public final void h(g10 g10Var, ActionMode actionMode) {
        if (g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                yx1.L6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override
    public final void k(az8 az8Var) {
        this.J.d.x0(az8Var);
    }
}
