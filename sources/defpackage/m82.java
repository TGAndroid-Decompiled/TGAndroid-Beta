package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class m82 extends ms8 {
    public final o82 G;

    public m82(o82 o82Var, Context context, int i) {
        super(context, i, null, null);
        this.G = o82Var;
    }

    @Override
    public final void h(b00 b00Var, ActionMode actionMode) {
        if (b00Var.isFocused() && b00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                zv1.D6(menu, ((zv1) ((q82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        a73 a73Var = q82.E1;
        ((q82) this.G.e).q0(this, z);
    }

    @Override
    public final void k(ms8 ms8Var) {
        a73 a73Var = q82.E1;
        ((q82) this.G.e).r0(ms8Var);
    }

    @Override
    public final void l(b00 b00Var) {
        ((q82) this.G.e).d.A0(b00Var, true);
    }
}
