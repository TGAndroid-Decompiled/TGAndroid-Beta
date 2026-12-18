package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class fx8 extends nx8 {
    public final ix8 J;

    public fx8(ix8 ix8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = ix8Var;
    }

    @Override
    public final void j(boolean z) {
        this.J.d.v0(this, z);
    }

    @Override
    public final void k(nx8 nx8Var) {
        this.J.d.w0(nx8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        kx8 kx8Var = this.J.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        g00 g00Var = this.d;
        g00Var.getText().replace(g00Var.getSelectionStart(), g00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < kx8Var.n) {
            for (int length = kx8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = kx8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            kx8Var.w[i] = (CharSequence) arrayList.remove(0);
            kx8Var.H++;
            i++;
        }
        kx8Var.D0();
        kx8Var.k0 = (kx8Var.r0 + i) - 1;
        kx8Var.b.f();
        return true;
    }

    @Override
    public final void h(g00 g00Var, ActionMode actionMode) {
    }
}
