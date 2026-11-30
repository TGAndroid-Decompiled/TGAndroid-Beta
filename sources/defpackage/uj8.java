package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class uj8 extends bk8 {
    public final wj8 G;

    public uj8(wj8 wj8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = wj8Var;
    }

    @Override
    public final void h(py pyVar, ActionMode actionMode) {
        if (pyVar.isFocused() && pyVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                cv1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.G.d.m0(this, z);
    }

    @Override
    public final void k(bk8 bk8Var) {
        this.G.d.n0(bk8Var);
    }
}
