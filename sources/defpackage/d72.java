package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class d72 extends in8 {
    public final int J;
    public final st K;

    public d72(st stVar, Context context, int i, wue wueVar, int i2) {
        super(context, i, null, wueVar);
        this.K = stVar;
        this.J = i2;
    }

    @Override
    public final void h(l00 l00Var, ActionMode actionMode) {
        i72 i72Var = (i72) this.K.e;
        if (!i72Var.M && this.J == 11 && l00Var.isFocused() && l00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                wu1.M6(menu, ((wu1) i72Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        t43 t43Var = i72.H1;
        ((i72) this.K.e).p0(this, z);
    }

    @Override
    public final void k(in8 in8Var) {
        t43 t43Var = i72.H1;
        ((i72) this.K.e).q0(in8Var);
    }

    @Override
    public final void l(l00 l00Var) {
        ((i72) this.K.e).d.z0(l00Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        i72 i72Var = (i72) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        l00 l00Var = this.d;
        l00Var.getText().replace(l00Var.getSelectionStart(), l00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < i72Var.b0) {
            for (int length = i72Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = i72Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            i72Var.c0[i] = (CharSequence) arrayList.remove(0);
            i72Var.e0++;
            i++;
        }
        t43 t43Var = i72.H1;
        i72Var.B0();
        i72Var.z0 = (i72Var.I0 + i) - 1;
        i72Var.O.setItemAnimator(i72Var.P);
        i72Var.N.f();
        return true;
    }
}
