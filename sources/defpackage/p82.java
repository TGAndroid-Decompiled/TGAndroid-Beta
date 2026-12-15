package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class p82 extends uq8 {
    public final int G;
    public final t82 H;

    public p82(t82 t82Var, Context context, int i, ayb aybVar, int i2) {
        super(context, i, null, aybVar);
        this.H = t82Var;
        this.G = i2;
    }

    @Override
    public final void h(a00 a00Var, ActionMode actionMode) {
        v82 v82Var = (v82) this.H.e;
        if (!v82Var.J && this.G == 11 && a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                gw1.D6(menu, ((gw1) v82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        f73 f73Var = v82.E1;
        ((v82) this.H.e).q0(this, z);
    }

    @Override
    public final void k(uq8 uq8Var) {
        f73 f73Var = v82.E1;
        ((v82) this.H.e).r0(uq8Var);
    }

    @Override
    public final void l(a00 a00Var) {
        ((v82) this.H.e).d.A0(a00Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        v82 v82Var = (v82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        a00 a00Var = this.d;
        a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < v82Var.V) {
            for (int length = v82Var.W.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = v82Var.W;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            v82Var.W[i] = (CharSequence) arrayList.remove(0);
            v82Var.b0++;
            i++;
        }
        f73 f73Var = v82.E1;
        v82Var.C0();
        v82Var.w0 = (v82Var.F0 + i) - 1;
        v82Var.L.setItemAnimator(v82Var.M);
        v82Var.K.f();
        return true;
    }
}
