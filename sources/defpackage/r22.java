package defpackage;

import android.content.Context;
import android.view.View;
public final class r22 extends edc {
    static {
        edc.h(new edc());
    }

    public static fdc i(CharSequence charSequence, String str) {
        fdc L = fdc.L(r22.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        s22 s22Var = (s22) view;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        s22Var.b.setText(charSequence);
        s22Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new s22(context, ysbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
