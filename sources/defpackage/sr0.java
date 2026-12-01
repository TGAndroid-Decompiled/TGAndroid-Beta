package defpackage;

import android.content.Context;
import android.view.View;
public final class sr0 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        tr0 tr0Var = (tr0) view;
        w9c w9cVar = (w9c) fdcVar.H;
        tr0Var.a.setText(w9cVar.b);
        tr0Var.b.setText(w9cVar.c);
        if (tr0Var.c != z) {
            tr0Var.invalidate();
        }
        tr0Var.c = z;
        tr0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new tr0(context);
    }
}
