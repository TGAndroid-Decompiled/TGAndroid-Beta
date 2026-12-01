package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class hm8 extends pm8 {
    public final km8 G;

    public hm8(km8 km8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = km8Var;
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(pm8 pm8Var) {
        this.G.d.p0(pm8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        mm8 mm8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        bz bzVar = this.d;
        bzVar.getText().replace(bzVar.getSelectionStart(), bzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < mm8Var.n) {
            for (int length = mm8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = mm8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            mm8Var.w[i] = (CharSequence) arrayList.remove(0);
            mm8Var.E++;
            i++;
        }
        mm8Var.v0();
        mm8Var.h0 = (mm8Var.o0 + i) - 1;
        mm8Var.b.f();
        return true;
    }

    @Override
    public final void h(bz bzVar, ActionMode actionMode) {
    }
}
