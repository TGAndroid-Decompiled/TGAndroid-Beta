package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class eo8 extends mo8 {
    public final ho8 G;

    public eo8(ho8 ho8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = ho8Var;
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(mo8 mo8Var) {
        this.G.d.p0(mo8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        jo8 jo8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        pz pzVar = this.d;
        pzVar.getText().replace(pzVar.getSelectionStart(), pzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < jo8Var.n) {
            for (int length = jo8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = jo8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            jo8Var.w[i] = (CharSequence) arrayList.remove(0);
            jo8Var.E++;
            i++;
        }
        jo8Var.v0();
        jo8Var.h0 = (jo8Var.o0 + i) - 1;
        jo8Var.b.f();
        return true;
    }

    @Override
    public final void h(pz pzVar, ActionMode actionMode) {
    }
}
