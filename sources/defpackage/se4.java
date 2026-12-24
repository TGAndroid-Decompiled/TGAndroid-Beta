package defpackage;

import android.content.Context;
import android.view.View;
public final class se4 extends gtc {
    static {
        gtc.h(new gtc());
    }

    public static htc i(String str, CharSequence charSequence, int i) {
        htc M = htc.M(se4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((te4) view).a(htcVar.A, htcVar.m, htcVar.n);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new te4(0, h8cVar, context);
    }
}
