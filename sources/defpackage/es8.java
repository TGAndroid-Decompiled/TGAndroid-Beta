package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class es8 extends ms8 {
    public final hs8 G;

    public es8(hs8 hs8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = hs8Var;
    }

    @Override
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override
    public final void k(ms8 ms8Var) {
        this.G.d.q0(ms8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        js8 js8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        b00 b00Var = this.d;
        b00Var.getText().replace(b00Var.getSelectionStart(), b00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < js8Var.n) {
            for (int length = js8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = js8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            js8Var.w[i] = (CharSequence) arrayList.remove(0);
            js8Var.E++;
            i++;
        }
        js8Var.w0();
        js8Var.h0 = (js8Var.o0 + i) - 1;
        js8Var.b.f();
        return true;
    }

    @Override
    public final void h(b00 b00Var, ActionMode actionMode) {
    }
}
