package defpackage;

import android.content.Context;
import android.view.View;
public final class lh1 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        mh1 mh1Var = (mh1) view;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        mh1Var.setText(charSequence);
        mh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new mh1(context, wqbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
