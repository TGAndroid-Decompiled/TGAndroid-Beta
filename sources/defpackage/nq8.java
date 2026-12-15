package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class nq8 extends uq8 {
    public final pq8 G;

    public nq8(pq8 pq8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = pq8Var;
    }

    @Override
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                gw1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override
    public final void k(uq8 uq8Var) {
        this.G.d.q0(uq8Var);
    }
}
