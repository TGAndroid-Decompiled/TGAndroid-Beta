package defpackage;

import android.content.Context;
import android.view.View;
public final class sr0 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        tr0 tr0Var = (tr0) view;
        t9c t9cVar = (t9c) cdcVar.H;
        tr0Var.a.setText(t9cVar.b);
        tr0Var.b.setText(t9cVar.c);
        if (tr0Var.c != z) {
            tr0Var.invalidate();
        }
        tr0Var.c = z;
        tr0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new tr0(context);
    }
}
