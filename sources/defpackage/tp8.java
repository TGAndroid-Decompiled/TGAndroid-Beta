package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class tp8 extends aq8 {
    public final vp8 G;

    public tp8(vp8 vp8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = vp8Var;
    }

    @Override
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                kw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(aq8 aq8Var) {
        this.G.d.p0(aq8Var);
    }
}
