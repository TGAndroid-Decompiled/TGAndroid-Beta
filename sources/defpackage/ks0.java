package defpackage;

import android.content.Context;
import android.view.View;
public final class ks0 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ls0 ls0Var = (ls0) view;
        lcc lccVar = (lcc) yfcVar.H;
        ls0Var.a.setText(lccVar.b);
        ls0Var.b.setText(lccVar.c);
        if (ls0Var.c != z) {
            ls0Var.invalidate();
        }
        ls0Var.c = z;
        ls0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new ls0(context);
    }
}
