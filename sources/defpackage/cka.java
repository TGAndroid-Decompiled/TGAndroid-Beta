package defpackage;

import android.content.Context;
import android.view.View;
public final class cka extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        Object obj = sgcVar.H;
        if (obj instanceof n09) {
            n09 n09Var = (n09) obj;
            ((eka) view).b(sgcVar.m, n09Var.d, n09Var.e, z);
        } else if (obj instanceof ki7) {
            ((eka) view).a(sgcVar.m, ((ki7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new eka(context);
    }
}
