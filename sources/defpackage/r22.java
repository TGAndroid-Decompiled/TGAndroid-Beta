package defpackage;

import android.content.Context;
import android.view.View;
public final class r22 extends bdc {
    static {
        bdc.h(new bdc());
    }

    public static cdc i(CharSequence charSequence, String str) {
        cdc K = cdc.K(r22.class);
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        s22 s22Var = (s22) view;
        CharSequence charSequence = cdcVar.m;
        CharSequence charSequence2 = cdcVar.n;
        s22Var.b.setText(charSequence);
        s22Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new s22(context, vsbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
