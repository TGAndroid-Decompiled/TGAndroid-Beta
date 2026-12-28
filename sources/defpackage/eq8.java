package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class eq8 extends lq8 {
    public final gq8 J;

    public eq8(gq8 gq8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = gq8Var;
    }

    @Override
    public final void h(p00 p00Var, ActionMode actionMode) {
        if (p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                yv1.M6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override
    public final void k(lq8 lq8Var) {
        this.J.d.x0(lq8Var);
    }
}
