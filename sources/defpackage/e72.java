package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class e72 extends kl8 {
    public final s20 G;

    public e72(s20 s20Var, Context context, int i) {
        super(context, i, null, null);
        this.G = s20Var;
    }

    @Override
    public final void h(py pyVar, ActionMode actionMode) {
        if (pyVar.isFocused() && pyVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                cv1.D6(menu, ((cv1) ((h72) this.G.e).b.Z1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        ((h72) this.G.e).b0(this, z);
    }

    @Override
    public final void k(kl8 kl8Var) {
        ((h72) this.G.e).c0(kl8Var);
    }

    @Override
    public final void l(py pyVar) {
        ((h72) this.G.e).b.d1(pyVar, true);
    }
}
