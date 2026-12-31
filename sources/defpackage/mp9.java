package defpackage;

import android.content.Context;
import android.view.View;
public final class mp9 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        urc urcVar;
        np9 np9Var = (np9) view;
        hm0 hm0Var = (hm0) affVar.H;
        vl9 vl9Var = (vl9) affVar.I;
        gk9 gk9Var = np9Var.r;
        np9Var.a = hm0Var;
        np9Var.s = vl9Var;
        np9Var.g(pm.M(16.0f), pm.M(1.0f), pm.M(16.0f), pm.M(8.0f));
        np9Var.c(hm0Var);
        if (vl9Var != null) {
            urcVar = (urc) vl9Var.a.x3.get(Long.valueOf(hm0Var.t));
        } else {
            urcVar = null;
        }
        if (!String.valueOf(gk9Var.getText()).equals(eq9.l(urcVar))) {
            gk9Var.setTextSilently(wx3.m(eq9.r(urcVar, null, true), gk9Var.getPaint().getFontMetricsInt(), false, null, 0));
            gk9Var.f();
        }
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new np9(context, wueVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
