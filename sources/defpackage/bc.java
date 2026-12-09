package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends rgc {
    static {
        rgc.h(new rgc());
    }

    public static sgc i(int i, int i2, CharSequence charSequence, String str) {
        sgc L = sgc.L(bc.class);
        L.d = i;
        L.A = i2;
        L.k = 2131231110;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((cc) view).a(sgcVar.A, sgcVar.k, sgcVar.m, sgcVar.n);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new cc(context, iwbVar);
    }
}
