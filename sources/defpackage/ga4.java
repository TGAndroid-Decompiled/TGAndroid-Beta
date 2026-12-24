package defpackage;

import android.content.Context;
import android.view.View;
public final class ga4 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ha4 ha4Var = (ha4) view;
        ha4Var.n = (kyc) htcVar.H;
        ha4Var.r = htcVar;
        ha4Var.b(htcVar.A, false);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new ha4(context, h8cVar);
    }
}
