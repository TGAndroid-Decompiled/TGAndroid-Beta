package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
public final class bn8 extends in8 {
    public final st J;

    public bn8(st stVar, Context context, int i) {
        super(context, i, null, null);
        this.J = stVar;
    }

    @Override
    public final void j(boolean z) {
        ((fn8) this.J.e).v0(this, z);
    }

    @Override
    public final void k(in8 in8Var) {
        ((fn8) this.J.e).w0(in8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        fn8 fn8Var = (fn8) this.J.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        l00 l00Var = this.d;
        l00Var.getText().replace(l00Var.getSelectionStart(), l00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < fn8Var.n) {
            for (int length = fn8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = fn8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            fn8Var.w[i] = (CharSequence) arrayList.remove(0);
            fn8Var.H++;
            i++;
        }
        fn8Var.C0();
        fn8Var.k0 = (fn8Var.r0 + i) - 1;
        fn8Var.b.f();
        return true;
    }

    @Override
    public final void h(l00 l00Var, ActionMode actionMode) {
    }
}
