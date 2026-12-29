package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class j82 extends ds8 {
    public final int J;
    public final n82 K;

    public j82(n82 n82Var, Context context, int i, ule uleVar, int i2) {
        super(context, i, null, uleVar);
        this.K = n82Var;
        this.J = i2;
    }

    @Override
    public final void h(p00 p00Var, ActionMode actionMode) {
        p82 p82Var = (p82) this.K.e;
        if (!p82Var.M && this.J == 11 && p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                yv1.M6(menu, ((yv1) p82Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        i63 i63Var = p82.H1;
        ((p82) this.K.e).q0(this, z);
    }

    @Override
    public final void k(ds8 ds8Var) {
        i63 i63Var = p82.H1;
        ((p82) this.K.e).r0(ds8Var);
    }

    @Override
    public final void l(p00 p00Var) {
        ((p82) this.K.e).d.A0(p00Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        p82 p82Var = (p82) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        p00 p00Var = this.d;
        p00Var.getText().replace(p00Var.getSelectionStart(), p00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < p82Var.b0) {
            for (int length = p82Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = p82Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            p82Var.c0[i] = (CharSequence) arrayList.remove(0);
            p82Var.e0++;
            i++;
        }
        i63 i63Var = p82.H1;
        p82Var.C0();
        p82Var.z0 = (p82Var.I0 + i) - 1;
        p82Var.O.setItemAnimator(p82Var.P);
        p82Var.N.f();
        return true;
    }
}
