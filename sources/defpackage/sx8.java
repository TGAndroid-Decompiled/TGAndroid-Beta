package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class sx8 extends ay8 {
    public final vx8 J;

    public sx8(vx8 vx8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = vx8Var;
    }

    @Override
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override
    public final void k(ay8 ay8Var) {
        this.J.d.x0(ay8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        xx8 xx8Var = this.J.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        g10 g10Var = this.d;
        g10Var.getText().replace(g10Var.getSelectionStart(), g10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < xx8Var.n) {
            for (int length = xx8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = xx8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            xx8Var.w[i] = (CharSequence) arrayList.remove(0);
            xx8Var.H++;
            i++;
        }
        xx8Var.D0();
        xx8Var.k0 = (xx8Var.r0 + i) - 1;
        xx8Var.b.f();
        return true;
    }

    @Override
    public final void h(g10 g10Var, ActionMode actionMode) {
    }
}
