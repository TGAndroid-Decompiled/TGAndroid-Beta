package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class dm8 extends lm8 {
    public final gm8 G;

    public dm8(gm8 gm8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = gm8Var;
    }

    @Override
    public final void j(boolean z) {
        this.G.d.n0(this, z);
    }

    @Override
    public final void k(lm8 lm8Var) {
        this.G.d.o0(lm8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        im8 im8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        bz bzVar = this.d;
        bzVar.getText().replace(bzVar.getSelectionStart(), bzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < im8Var.n) {
            for (int length = im8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = im8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            im8Var.w[i] = (CharSequence) arrayList.remove(0);
            im8Var.E++;
            i++;
        }
        im8Var.u0();
        im8Var.h0 = (im8Var.o0 + i) - 1;
        im8Var.b.f();
        return true;
    }

    @Override
    public final void h(bz bzVar, ActionMode actionMode) {
    }
}
