package defpackage;

import android.content.Context;
import android.view.View;
public final class ng1 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        og1 og1Var = (og1) view;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        og1Var.setText(charSequence);
        og1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new og1(context, trbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
