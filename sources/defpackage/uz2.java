package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class uz2 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        n7a n7aVar = (n7a) view;
        n7aVar.w = (TLRPC.TL_help_country) cdcVar.H;
        n7aVar.f();
        n7aVar.setDivider(z);
        n7aVar.c(cdcVar.e, false);
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        return cdcVar.I(cdcVar2);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        n7a n7aVar = new n7a(context, vsbVar);
        n7aVar.setBackground(null);
        return n7aVar;
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        return cdcVar.J(cdcVar2);
    }
}
