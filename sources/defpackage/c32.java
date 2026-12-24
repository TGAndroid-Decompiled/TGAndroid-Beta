package defpackage;

import android.content.Context;
import android.view.View;
public final class c32 extends xkc {
    static {
        xkc.h(new xkc());
    }

    public static ykc i(CharSequence charSequence, String str) {
        ykc M = ykc.M(c32.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        d32 d32Var = (d32) view;
        CharSequence charSequence = ykcVar.m;
        CharSequence charSequence2 = ykcVar.n;
        d32Var.b.setText(charSequence);
        d32Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new d32(context, k0cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
