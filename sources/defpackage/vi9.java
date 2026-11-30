package defpackage;

import android.content.Context;
import android.view.View;
public final class vi9 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        wi9 wi9Var = (wi9) view;
        mk0 mk0Var = (mk0) accVar.H;
        wi9Var.a = mk0Var;
        wi9Var.F = (ui9) accVar.I;
        wi9Var.c(mk0Var);
        wi9Var.i();
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        wi9 wi9Var = new wi9(i, trbVar, context);
        wi9Var.setBackground(new kk9(xrb.v0(xrb.d6, trbVar)));
        return wi9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
