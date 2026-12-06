package defpackage;

import android.content.Context;
import android.view.View;
public final class sh1 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        th1 th1Var = (th1) view;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        th1Var.setText(charSequence);
        th1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new th1(context, nvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
