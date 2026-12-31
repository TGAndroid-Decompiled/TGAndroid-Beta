package defpackage;

import android.content.Context;
import android.view.View;
public final class kh1 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        lh1 lh1Var = (lh1) view;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        lh1Var.setText(charSequence);
        lh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new lh1(context, wueVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
