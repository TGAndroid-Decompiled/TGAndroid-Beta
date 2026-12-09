package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class s82 extends aq8 {
    public final int G;
    public final a40 H;

    public s82(a40 a40Var, Context context, int i, iwb iwbVar, int i2) {
        super(context, i, null, iwbVar);
        this.H = a40Var;
        this.G = i2;
    }

    @Override
    public final void h(a00 a00Var, ActionMode actionMode) {
        x82 x82Var = (x82) this.H.e;
        if (!x82Var.J && this.G == 11 && a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                kw1.E6(menu, ((kw1) x82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        t63 t63Var = x82.E1;
        ((x82) this.H.e).p0(this, z);
    }

    @Override
    public final void k(aq8 aq8Var) {
        t63 t63Var = x82.E1;
        ((x82) this.H.e).q0(aq8Var);
    }

    @Override
    public final void l(a00 a00Var) {
        ((x82) this.H.e).d.A0(a00Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        x82 x82Var = (x82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        a00 a00Var = this.d;
        a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < x82Var.V) {
            for (int length = x82Var.W.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = x82Var.W;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            x82Var.W[i] = (CharSequence) arrayList.remove(0);
            x82Var.b0++;
            i++;
        }
        t63 t63Var = x82.E1;
        x82Var.B0();
        x82Var.w0 = (x82Var.F0 + i) - 1;
        x82Var.L.setItemAnimator(x82Var.M);
        x82Var.K.f();
        return true;
    }
}
