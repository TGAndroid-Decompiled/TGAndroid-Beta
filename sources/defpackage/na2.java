package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class na2 extends ay8 {
    public final int J;
    public final ra2 K;

    public na2(ra2 ra2Var, Context context, int i, z6c z6cVar, int i2) {
        super(context, i, null, z6cVar);
        this.K = ra2Var;
        this.J = i2;
    }

    @Override
    public final void h(g10 g10Var, ActionMode actionMode) {
        ta2 ta2Var = (ta2) this.K.e;
        if (!ta2Var.M && this.J == 11 && g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                wx1.L6(menu, ((wx1) ta2Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        k93 k93Var = ta2.H1;
        ((ta2) this.K.e).p0(this, z);
    }

    @Override
    public final void k(ay8 ay8Var) {
        k93 k93Var = ta2.H1;
        ((ta2) this.K.e).q0(ay8Var);
    }

    @Override
    public final void l(g10 g10Var) {
        ((ta2) this.K.e).d.A0(g10Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        ta2 ta2Var = (ta2) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        g10 g10Var = this.d;
        g10Var.getText().replace(g10Var.getSelectionStart(), g10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < ta2Var.b0) {
            for (int length = ta2Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = ta2Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            ta2Var.c0[i] = (CharSequence) arrayList.remove(0);
            ta2Var.e0++;
            i++;
        }
        k93 k93Var = ta2.H1;
        ta2Var.C0();
        ta2Var.z0 = (ta2Var.I0 + i) - 1;
        ta2Var.O.setItemAnimator(ta2Var.P);
        ta2Var.N.f();
        return true;
    }
}
