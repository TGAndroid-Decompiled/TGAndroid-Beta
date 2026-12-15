package defpackage;

import android.content.Context;
import android.view.View;
public final class j32 extends yhc {
    static {
        yhc.h(new yhc());
    }

    public static zhc i(CharSequence charSequence, String str) {
        zhc M = zhc.M(j32.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        k32 k32Var = (k32) view;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        k32Var.b.setText(charSequence);
        k32Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new k32(context, rxbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
