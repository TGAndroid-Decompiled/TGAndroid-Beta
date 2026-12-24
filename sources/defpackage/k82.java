package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;
public final class k82 extends ms8 {
    public final int G;
    public final o82 H;

    public k82(o82 o82Var, Context context, int i, k0c k0cVar, int i2) {
        super(context, i, null, k0cVar);
        this.H = o82Var;
        this.G = i2;
    }

    @Override
    public final void h(b00 b00Var, ActionMode actionMode) {
        q82 q82Var = (q82) this.H.e;
        if (!q82Var.J && this.G == 11 && b00Var.isFocused() && b00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                zv1.D6(menu, ((zv1) q82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        a73 a73Var = q82.E1;
        ((q82) this.H.e).q0(this, z);
    }

    @Override
    public final void k(ms8 ms8Var) {
        a73 a73Var = q82.E1;
        ((q82) this.H.e).r0(ms8Var);
    }

    @Override
    public final void l(b00 b00Var) {
        ((q82) this.H.e).d.A0(b00Var, true);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        q82 q82Var = (q82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        b00 b00Var = this.d;
        b00Var.getText().replace(b00Var.getSelectionStart(), b00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < q82Var.V) {
            for (int length = q82Var.W.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = q82Var.W;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            q82Var.W[i] = (CharSequence) arrayList.remove(0);
            q82Var.b0++;
            i++;
        }
        a73 a73Var = q82.E1;
        q82Var.C0();
        q82Var.w0 = (q82Var.F0 + i) - 1;
        q82Var.L.setItemAnimator(q82Var.M);
        q82Var.K.f();
        return true;
    }
}
