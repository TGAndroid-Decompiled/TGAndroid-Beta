package defpackage;

import android.content.Context;
import android.view.View;
public final class gfa extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((hfa) view).set(accVar.A);
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (accVar.A == accVar2.A) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new hfa(context, trbVar);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d) {
            return true;
        }
        return false;
    }
}
