package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class bz2 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        n6a n6aVar = (n6a) view;
        n6aVar.w = (TLRPC.TL_help_country) accVar.H;
        n6aVar.f();
        n6aVar.setDivider(z);
        n6aVar.c(accVar.e, false);
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        return accVar.I(accVar2);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        n6a n6aVar = new n6a(context, trbVar);
        n6aVar.setBackground(null);
        return n6aVar;
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.J(accVar2);
    }
}
