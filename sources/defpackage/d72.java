package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class d72 extends bk8 {
    public final s20 G;

    public d72(s20 s20Var, Context context, int i) {
        super(context, i, null, null);
        this.G = s20Var;
    }

    @Override
    public final void h(py pyVar, ActionMode actionMode) {
        if (pyVar.isFocused() && pyVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                cv1.D6(menu, ((cv1) ((g72) this.G.e).b.Z1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        ((g72) this.G.e).a0(this, z);
    }

    @Override
    public final void k(bk8 bk8Var) {
        ((g72) this.G.e).b0(bk8Var);
    }

    @Override
    public final void l(py pyVar) {
        ((g72) this.G.e).b.d1(pyVar, true);
    }
}
