package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class tx8 extends ay8 {
    public final vx8 J;

    public tx8(vx8 vx8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = vx8Var;
    }

    @Override
    public final void h(g10 g10Var, ActionMode actionMode) {
        if (g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                wx1.L6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override
    public final void k(ay8 ay8Var) {
        this.J.d.x0(ay8Var);
    }
}
