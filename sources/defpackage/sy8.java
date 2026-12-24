package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class sy8 extends az8 {
    public final vy8 J;

    public sy8(vy8 vy8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = vy8Var;
    }

    @Override
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override
    public final void k(az8 az8Var) {
        this.J.d.x0(az8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        xy8 xy8Var = this.J.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        g10 g10Var = this.d;
        g10Var.getText().replace(g10Var.getSelectionStart(), g10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < xy8Var.n) {
            for (int length = xy8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = xy8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            xy8Var.w[i] = (CharSequence) arrayList.remove(0);
            xy8Var.H++;
            i++;
        }
        xy8Var.D0();
        xy8Var.k0 = (xy8Var.r0 + i) - 1;
        xy8Var.b.f();
        return true;
    }

    @Override
    public final void h(g10 g10Var, ActionMode actionMode) {
    }
}
