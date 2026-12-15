package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class jq8 extends qq8 {
    public final lq8 G;

    public jq8(lq8 lq8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = lq8Var;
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
    public final void k(qq8 qq8Var) {
        this.G.d.q0(qq8Var);
    }
}
