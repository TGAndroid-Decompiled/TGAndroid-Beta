package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class jp8 extends qp8 {
    public final lp8 G;

    public jp8(lp8 lp8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = lp8Var;
    }

    @Override
    public final void h(zz zzVar, ActionMode actionMode) {
        if (zzVar.isFocused() && zzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                hw1.F6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override
    public final void k(qp8 qp8Var) {
        this.G.d.q0(qp8Var);
    }
}
