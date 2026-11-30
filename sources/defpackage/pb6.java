package defpackage;

import android.content.Context;
import android.view.View;
public final class pb6 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((qb6) view).set((vb6) accVar.H);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        qb6 qb6Var = new qb6(i, context, false);
        qb6Var.setLayoutParams(new gb9(-2, -2));
        return qb6Var;
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.H == accVar2.H) {
            return true;
        }
        return false;
    }
}
