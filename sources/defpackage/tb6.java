package defpackage;

import android.content.Context;
import android.view.View;
public final class tb6 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((ub6) view).set((wb6) accVar.H);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new ub6(context);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.H == accVar2.H) {
            return true;
        }
        return false;
    }
}
