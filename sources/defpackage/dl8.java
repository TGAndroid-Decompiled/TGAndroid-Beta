package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class dl8 extends kl8 {
    public final fl8 G;

    public dl8(fl8 fl8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = fl8Var;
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
        this.G.d.n0(this, z);
    }

    @Override
    public final void k(kl8 kl8Var) {
        this.G.d.o0(kl8Var);
    }
}
