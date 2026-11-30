package defpackage;

import android.content.Context;
import android.view.View;
public final class hr0 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ir0 ir0Var = (ir0) view;
        r8c r8cVar = (r8c) accVar.H;
        ir0Var.a.setText(r8cVar.b);
        ir0Var.b.setText(r8cVar.c);
        if (ir0Var.c != z) {
            ir0Var.invalidate();
        }
        ir0Var.c = z;
        ir0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new ir0(context);
    }
}
