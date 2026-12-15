package defpackage;

import android.content.Context;
import android.view.View;
public final class dc extends yhc {
    static {
        yhc.h(new yhc());
    }

    public static zhc i(int i, String str, String str2) {
        zhc M = zhc.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((ec) view).a(zhcVar.k, zhcVar.m, zhcVar.n);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new ec(rxbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
