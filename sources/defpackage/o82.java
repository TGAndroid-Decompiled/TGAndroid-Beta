package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class o82 extends to8 {
    public final int G;
    public final v30 H;

    public o82(v30 v30Var, Context context, int i, nvb nvbVar, int i2) {
        super(context, i, null, nvbVar);
        this.H = v30Var;
        this.G = i2;
    }

    @Override
    public final void h(uz uzVar, ActionMode actionMode) {
        t82 t82Var = (t82) this.H.e;
        if (!t82Var.J && this.G == 11 && uzVar.isFocused() && uzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                gw1.E6(menu, ((gw1) t82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        n63 n63Var = t82.E1;
        ((t82) this.H.e).p0(this, z);
    }

    @Override
    public final void k(to8 to8Var) {
        n63 n63Var = t82.E1;
        ((t82) this.H.e).q0(to8Var);
    }

    @Override
    public final void l(uz uzVar) {
        ((t82) this.H.e).d.A0(uzVar, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        t82 t82Var = (t82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        uz uzVar = this.d;
        uzVar.getText().replace(uzVar.getSelectionStart(), uzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < t82Var.V) {
            for (int length = t82Var.W.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = t82Var.W;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            t82Var.W[i] = (CharSequence) arrayList.remove(0);
            t82Var.b0++;
            i++;
        }
        n63 n63Var = t82.E1;
        t82Var.B0();
        t82Var.w0 = (t82Var.F0 + i) - 1;
        t82Var.L.setItemAnimator(t82Var.M);
        t82Var.K.f();
        return true;
    }
}
