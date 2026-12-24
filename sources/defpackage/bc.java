package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends gtc {
    static {
        gtc.h(new gtc());
    }

    public static htc i(int i, int i2, CharSequence charSequence, String str) {
        htc M = htc.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = 2131231111;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((cc) view).a(htcVar.A, htcVar.k, htcVar.m, htcVar.n);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new cc(context, h8cVar);
    }
}
