package defpackage;

import android.content.Context;
import android.view.View;
public final class pj1 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        qj1 qj1Var = (qj1) view;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        qj1Var.setText(charSequence);
        qj1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new qj1(context, h8cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
