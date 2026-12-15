package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class oq8 extends wq8 {
    public final rq8 G;

    public oq8(rq8 rq8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = rq8Var;
    }

    @Override
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override
    public final void k(wq8 wq8Var) {
        this.G.d.q0(wq8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        tq8 tq8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        a00 a00Var = this.d;
        a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < tq8Var.n) {
            for (int length = tq8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = tq8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            tq8Var.w[i] = (CharSequence) arrayList.remove(0);
            tq8Var.E++;
            i++;
        }
        tq8Var.w0();
        tq8Var.h0 = (tq8Var.o0 + i) - 1;
        tq8Var.b.f();
        return true;
    }

    @Override
    public final void h(a00 a00Var, ActionMode actionMode) {
    }
}
