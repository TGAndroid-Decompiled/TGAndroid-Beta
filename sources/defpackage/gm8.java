package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class gm8 extends om8 {
    public final jm8 G;

    public gm8(jm8 jm8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = jm8Var;
    }

    @Override
    public final void j(boolean z) {
        this.G.d.n0(this, z);
    }

    @Override
    public final void k(om8 om8Var) {
        this.G.d.o0(om8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        lm8 lm8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        bz bzVar = this.d;
        bzVar.getText().replace(bzVar.getSelectionStart(), bzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < lm8Var.n) {
            for (int length = lm8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = lm8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            lm8Var.w[i] = (CharSequence) arrayList.remove(0);
            lm8Var.E++;
            i++;
        }
        lm8Var.u0();
        lm8Var.h0 = (lm8Var.o0 + i) - 1;
        lm8Var.b.f();
        return true;
    }

    @Override
    public final void h(bz bzVar, ActionMode actionMode) {
    }
}
