package defpackage;

import android.content.Context;
import android.view.View;
public final class e32 extends qfc {
    static {
        qfc.h(new qfc());
    }

    public static rfc i(CharSequence charSequence, String str) {
        rfc L = rfc.L(e32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        f32 f32Var = (f32) view;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        f32Var.b.setText(charSequence);
        f32Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new f32(context, hvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
