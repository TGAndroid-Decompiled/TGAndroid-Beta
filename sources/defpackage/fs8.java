package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class fs8 extends ms8 {
    public final hs8 G;

    public fs8(hs8 hs8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = hs8Var;
    }

    @Override
    public final void h(b00 b00Var, ActionMode actionMode) {
        if (b00Var.isFocused() && b00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                zv1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override
    public final void k(ms8 ms8Var) {
        this.G.d.q0(ms8Var);
    }
}
