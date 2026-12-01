package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class hm8 extends om8 {
    public final jm8 G;

    public hm8(jm8 jm8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = jm8Var;
    }

    @Override
    public final void h(bz bzVar, ActionMode actionMode) {
        if (bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                ov1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.G.d.n0(this, z);
    }

    @Override
    public final void k(om8 om8Var) {
        this.G.d.o0(om8Var);
    }
}
