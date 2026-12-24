package defpackage;

import android.content.Context;
import android.view.View;
public final class uh1 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        vh1 vh1Var = (vh1) view;
        CharSequence charSequence = ykcVar.m;
        CharSequence charSequence2 = ykcVar.n;
        vh1Var.setText(charSequence);
        vh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new vh1(context, k0cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
