package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class vr8 extends ds8 {
    public final yr8 J;

    public vr8(yr8 yr8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = yr8Var;
    }

    @Override
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override
    public final void k(ds8 ds8Var) {
        this.J.d.x0(ds8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        as8 as8Var = this.J.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        p00 p00Var = this.d;
        p00Var.getText().replace(p00Var.getSelectionStart(), p00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < as8Var.n) {
            for (int length = as8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = as8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            as8Var.w[i] = (CharSequence) arrayList.remove(0);
            as8Var.H++;
            i++;
        }
        as8Var.D0();
        as8Var.k0 = (as8Var.r0 + i) - 1;
        as8Var.b.f();
        return true;
    }

    @Override
    public final void h(p00 p00Var, ActionMode actionMode) {
    }
}
