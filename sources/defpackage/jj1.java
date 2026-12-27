package defpackage;

import android.content.Context;
import android.view.View;
public final class jj1 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        kj1 kj1Var = (kj1) view;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        kj1Var.setText(charSequence);
        kj1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new kj1(context, krdVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
