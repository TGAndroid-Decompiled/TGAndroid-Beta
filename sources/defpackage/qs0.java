package defpackage;

import android.content.Context;
import android.view.View;
public final class qs0 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        rs0 rs0Var = (rs0) view;
        dfc dfcVar = (dfc) kicVar.H;
        rs0Var.a.setText(dfcVar.b);
        rs0Var.b.setText(dfcVar.c);
        if (rs0Var.c != z) {
            rs0Var.invalidate();
        }
        rs0Var.c = z;
        rs0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new rs0(context);
    }
}
