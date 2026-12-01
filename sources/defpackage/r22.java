package defpackage;

import android.content.Context;
import android.view.View;
public final class r22 extends gdc {
    static {
        gdc.h(new gdc());
    }

    public static hdc i(CharSequence charSequence, String str) {
        hdc L = hdc.L(r22.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        s22 s22Var = (s22) view;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        s22Var.b.setText(charSequence);
        s22Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new s22(context, atbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
