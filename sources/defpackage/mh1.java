package defpackage;

import android.content.Context;
import android.view.View;
public final class mh1 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        nh1 nh1Var = (nh1) view;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        nh1Var.setText(charSequence);
        nh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new nh1(context, rtbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
