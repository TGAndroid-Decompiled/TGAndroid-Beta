package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class pq8 extends wq8 {
    public final rq8 G;

    public pq8(rq8 rq8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = rq8Var;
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
    public final void k(wq8 wq8Var) {
        this.G.d.q0(wq8Var);
    }
}
