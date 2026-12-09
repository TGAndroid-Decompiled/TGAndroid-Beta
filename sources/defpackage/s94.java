package defpackage;

import android.content.Context;
import android.view.View;
public final class s94 extends rgc {
    static {
        rgc.h(new rgc());
    }

    public static sgc i(String str, CharSequence charSequence, int i) {
        sgc L = sgc.L(s94.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((t94) view).a(sgcVar.A, sgcVar.m, sgcVar.n);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new t94(0, iwbVar, context);
    }
}
