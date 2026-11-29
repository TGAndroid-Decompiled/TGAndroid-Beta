package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class dk8 extends lk8 {
    public final gk8 G;

    public dk8(gk8 gk8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = gk8Var;
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(lk8 lk8Var) {
        this.G.d.p0(lk8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        ik8 ik8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        pz pzVar = this.d;
        pzVar.getText().replace(pzVar.getSelectionStart(), pzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < ik8Var.n) {
            for (int length = ik8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = ik8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            ik8Var.w[i] = (CharSequence) arrayList.remove(0);
            ik8Var.E++;
            i++;
        }
        ik8Var.v0();
        ik8Var.h0 = (ik8Var.o0 + i) - 1;
        ik8Var.b.f();
        return true;
    }

    @Override
    public final void h(pz pzVar, ActionMode actionMode) {
    }
}
