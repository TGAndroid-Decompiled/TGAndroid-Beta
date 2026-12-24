package defpackage;

import android.content.Context;
import android.view.View;
public final class dc extends gtc {
    static {
        gtc.h(new gtc());
    }

    public static htc i(int i, String str, String str2) {
        htc M = htc.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((ec) view).a(htcVar.k, htcVar.m, htcVar.n);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new ec(h8cVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
