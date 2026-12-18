package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class gx8 extends nx8 {
    public final ix8 J;

    public gx8(ix8 ix8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = ix8Var;
    }

    @Override
    public final void h(g00 g00Var, ActionMode actionMode) {
        if (g00Var.isFocused() && g00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                zw1.K6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.J.d.v0(this, z);
    }

    @Override
    public final void k(nx8 nx8Var) {
        this.J.d.w0(nx8Var);
    }
}
