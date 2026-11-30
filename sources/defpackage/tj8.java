package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class tj8 extends bk8 {
    public final wj8 G;

    public tj8(wj8 wj8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = wj8Var;
    }

    @Override
    public final void j(boolean z) {
        this.G.d.m0(this, z);
    }

    @Override
    public final void k(bk8 bk8Var) {
        this.G.d.n0(bk8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        yj8 yj8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        py pyVar = this.d;
        pyVar.getText().replace(pyVar.getSelectionStart(), pyVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < yj8Var.n) {
            for (int length = yj8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = yj8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            yj8Var.w[i] = (CharSequence) arrayList.remove(0);
            yj8Var.E++;
            i++;
        }
        yj8Var.t0();
        yj8Var.h0 = (yj8Var.o0 + i) - 1;
        yj8Var.b.f();
        return true;
    }

    @Override
    public final void h(py pyVar, ActionMode actionMode) {
    }
}
