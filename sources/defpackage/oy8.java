package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class oy8 extends vy8 {
    public final qy8 J;

    public oy8(qy8 qy8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = qy8Var;
    }

    @Override
    public final void h(e10 e10Var, ActionMode actionMode) {
        if (e10Var.isFocused() && e10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                rx1.M6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override
    public final void k(vy8 vy8Var) {
        this.J.d.x0(vy8Var);
    }
}
