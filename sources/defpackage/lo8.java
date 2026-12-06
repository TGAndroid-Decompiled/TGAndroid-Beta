package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class lo8 extends to8 {
    public final oo8 G;

    public lo8(oo8 oo8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = oo8Var;
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(to8 to8Var) {
        this.G.d.p0(to8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        qo8 qo8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        uz uzVar = this.d;
        uzVar.getText().replace(uzVar.getSelectionStart(), uzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < qo8Var.n) {
            for (int length = qo8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = qo8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            qo8Var.w[i] = (CharSequence) arrayList.remove(0);
            qo8Var.E++;
            i++;
        }
        qo8Var.v0();
        qo8Var.h0 = (qo8Var.o0 + i) - 1;
        qo8Var.b.f();
        return true;
    }

    @Override
    public final void h(uz uzVar, ActionMode actionMode) {
    }
}
