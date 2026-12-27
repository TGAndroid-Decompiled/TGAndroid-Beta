package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class ny8 extends vy8 {
    public final qy8 J;

    public ny8(qy8 qy8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = qy8Var;
    }

    @Override
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override
    public final void k(vy8 vy8Var) {
        this.J.d.x0(vy8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        sy8 sy8Var = this.J.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        e10 e10Var = this.d;
        e10Var.getText().replace(e10Var.getSelectionStart(), e10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < sy8Var.n) {
            for (int length = sy8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = sy8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            sy8Var.w[i] = (CharSequence) arrayList.remove(0);
            sy8Var.H++;
            i++;
        }
        sy8Var.D0();
        sy8Var.k0 = (sy8Var.r0 + i) - 1;
        sy8Var.b.f();
        return true;
    }

    @Override
    public final void h(e10 e10Var, ActionMode actionMode) {
    }
}
