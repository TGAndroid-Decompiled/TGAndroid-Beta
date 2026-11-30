package defpackage;

import android.content.Context;
import android.view.View;
public final class am2 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        bm2 bm2Var = new bm2(context, trbVar, (byte) 0);
        bm2Var.setIsSingleCell(true);
        bm2Var.setViewType(35);
        return bm2Var;
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
