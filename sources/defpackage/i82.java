package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class i82 extends lq8 {
    public final int J;
    public final m82 K;

    public i82(m82 m82Var, Context context, int i, wie wieVar, int i2) {
        super(context, i, null, wieVar);
        this.K = m82Var;
        this.J = i2;
    }

    @Override
    public final void h(p00 p00Var, ActionMode actionMode) {
        o82 o82Var = (o82) this.K.e;
        if (!o82Var.M && this.J == 11 && p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                yv1.M6(menu, ((yv1) o82Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        h63 h63Var = o82.H1;
        ((o82) this.K.e).q0(this, z);
    }

    @Override
    public final void k(lq8 lq8Var) {
        h63 h63Var = o82.H1;
        ((o82) this.K.e).r0(lq8Var);
    }

    @Override
    public final void l(p00 p00Var) {
        ((o82) this.K.e).d.A0(p00Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        o82 o82Var = (o82) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        p00 p00Var = this.d;
        p00Var.getText().replace(p00Var.getSelectionStart(), p00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < o82Var.b0) {
            for (int length = o82Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = o82Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            o82Var.c0[i] = (CharSequence) arrayList.remove(0);
            o82Var.e0++;
            i++;
        }
        h63 h63Var = o82.H1;
        o82Var.C0();
        o82Var.z0 = (o82Var.I0 + i) - 1;
        o82Var.O.setItemAnimator(o82Var.P);
        o82Var.N.f();
        return true;
    }
}
