package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class r82 extends qp8 {
    public final t82 G;

    public r82(t82 t82Var, Context context, int i) {
        super(context, i, null, null);
        this.G = t82Var;
    }

    @Override
    public final void h(zz zzVar, ActionMode actionMode) {
        if (zzVar.isFocused() && zzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                hw1.F6(menu, ((hw1) ((v82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        r63 r63Var = v82.E1;
        ((v82) this.G.e).p0(this, z);
    }

    @Override
    public final void k(qp8 qp8Var) {
        r63 r63Var = v82.E1;
        ((v82) this.G.e).q0(qp8Var);
    }

    @Override
    public final void l(zz zzVar) {
        ((v82) this.G.e).d.A0(zzVar, true);
    }
}
