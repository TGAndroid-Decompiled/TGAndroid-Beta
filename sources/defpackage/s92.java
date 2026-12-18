package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class s92 extends nx8 {
    public final int J;
    public final w92 K;

    public s92(w92 w92Var, Context context, int i, f6c f6cVar, int i2) {
        super(context, i, null, f6cVar);
        this.K = w92Var;
        this.J = i2;
    }

    @Override
    public final void h(g00 g00Var, ActionMode actionMode) {
        y92 y92Var = (y92) this.K.e;
        if (!y92Var.M && this.J == 11 && g00Var.isFocused() && g00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                zw1.K6(menu, ((zw1) y92Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        i83 i83Var = y92.H1;
        ((y92) this.K.e).p0(this, z);
    }

    @Override
    public final void k(nx8 nx8Var) {
        i83 i83Var = y92.H1;
        ((y92) this.K.e).q0(nx8Var);
    }

    @Override
    public final void l(g00 g00Var) {
        ((y92) this.K.e).d.A0(g00Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        y92 y92Var = (y92) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        g00 g00Var = this.d;
        g00Var.getText().replace(g00Var.getSelectionStart(), g00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < y92Var.b0) {
            for (int length = y92Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = y92Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            y92Var.c0[i] = (CharSequence) arrayList.remove(0);
            y92Var.e0++;
            i++;
        }
        i83 i83Var = y92.H1;
        y92Var.C0();
        y92Var.z0 = (y92Var.I0 + i) - 1;
        y92Var.O.setItemAnimator(y92Var.P);
        y92Var.N.f();
        return true;
    }
}
