package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class cn8 extends in8 {
    public final st J;

    public cn8(st stVar, Context context, int i) {
        super(context, i, null, null);
        this.J = stVar;
    }

    @Override
    public final void h(l00 l00Var, ActionMode actionMode) {
        if (l00Var.isFocused() && l00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                wu1.M6(menu, ((fn8) this.J.e).f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        ((fn8) this.J.e).v0(this, z);
    }

    @Override
    public final void k(in8 in8Var) {
        ((fn8) this.J.e).w0(in8Var);
    }
}
