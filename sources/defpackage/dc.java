package defpackage;

import android.content.Context;
import android.view.View;
public final class dc extends rgc {
    static {
        rgc.h(new rgc());
    }

    public static sgc i(int i, String str, String str2) {
        sgc L = sgc.L(dc.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((ec) view).a(sgcVar.k, sgcVar.m, sgcVar.n);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new ec(iwbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
