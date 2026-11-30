package defpackage;

import android.content.Context;
import android.view.View;
public final class a22 extends zbc {
    static {
        zbc.h(new zbc());
    }

    public static acc i(CharSequence charSequence, String str) {
        acc K = acc.K(a22.class);
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        b22 b22Var = (b22) view;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        b22Var.b.setText(charSequence);
        b22Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new b22(context, trbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
