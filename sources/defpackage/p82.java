package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class p82 extends qp8 {
    public final int G;
    public final t82 H;

    public p82(t82 t82Var, Context context, int i, ewb ewbVar, int i2) {
        super(context, i, null, ewbVar);
        this.H = t82Var;
        this.G = i2;
    }

    @Override
    public final void h(zz zzVar, ActionMode actionMode) {
        v82 v82Var = (v82) this.H.e;
        if (!v82Var.J && this.G == 11 && zzVar.isFocused() && zzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                hw1.F6(menu, ((hw1) v82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        r63 r63Var = v82.E1;
        ((v82) this.H.e).p0(this, z);
    }

    @Override
    public final void k(qp8 qp8Var) {
        r63 r63Var = v82.E1;
        ((v82) this.H.e).q0(qp8Var);
    }

    @Override
    public final void l(zz zzVar) {
        ((v82) this.H.e).d.A0(zzVar, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        v82 v82Var = (v82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        zz zzVar = this.d;
        zzVar.getText().replace(zzVar.getSelectionStart(), zzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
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
        r63 r63Var = v82.E1;
        v82Var.B0();
        v82Var.w0 = (v82Var.F0 + i) - 1;
        v82Var.L.setItemAnimator(v82Var.M);
        v82Var.K.f();
        return true;
    }
}
