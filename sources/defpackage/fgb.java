package defpackage;

import android.content.Context;
import android.view.View;
public final class fgb extends rgc {
    public static final int c = 0;
    public xs2 b;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void a(hf9 hf9Var, View view, sgc sgcVar) {
        boolean z;
        ora oraVar = (ora) view;
        if (sgcVar != null && sgcVar.h) {
            z = true;
        } else {
            z = false;
        }
        oraVar.l(z, false);
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ora oraVar = (ora) view;
        oraVar.k(sgcVar.w, (pa7) sgcVar.H, false);
        oraVar.i(sgcVar.e, false);
        oraVar.l(sgcVar.h, false);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        if (this.b == null) {
            this.b = new xs2(context, iwbVar);
        }
        ora oraVar = new ora(context, this.b, i);
        oraVar.x0 = true;
        oraVar.e0 = true;
        return oraVar;
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.r == sgcVar2.r && sgcVar.e == sgcVar2.e && sgcVar.C == sgcVar2.C) {
            return true;
        }
        return false;
    }
}
