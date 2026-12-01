package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class v7a extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        w7a w7aVar = (w7a) view;
        w7aVar.setUser((TLRPC.User) cdcVar.H);
        w7aVar.c(cdcVar.e, false);
        w7aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new w7a(context, true, false, vsbVar, false);
    }
}
