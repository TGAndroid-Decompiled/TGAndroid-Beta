package defpackage;

import android.content.Context;
import android.view.View;
public final class n32 extends rgc {
    static {
        rgc.h(new rgc());
    }

    public static sgc i(CharSequence charSequence, String str) {
        sgc L = sgc.L(n32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        o32 o32Var = (o32) view;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        o32Var.b.setText(charSequence);
        o32Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new o32(context, iwbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
