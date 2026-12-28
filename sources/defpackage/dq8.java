package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class dq8 extends lq8 {
    public final gq8 J;

    public dq8(gq8 gq8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = gq8Var;
    }

    @Override
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override
    public final void k(lq8 lq8Var) {
        this.J.d.x0(lq8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        iq8 iq8Var = this.J.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        p00 p00Var = this.d;
        p00Var.getText().replace(p00Var.getSelectionStart(), p00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < iq8Var.n) {
            for (int length = iq8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = iq8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            iq8Var.w[i] = (CharSequence) arrayList.remove(0);
            iq8Var.H++;
            i++;
        }
        iq8Var.D0();
        iq8Var.k0 = (iq8Var.r0 + i) - 1;
        iq8Var.b.f();
        return true;
    }

    @Override
    public final void h(p00 p00Var, ActionMode actionMode) {
    }
}
