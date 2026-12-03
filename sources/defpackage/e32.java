package defpackage;

import android.content.Context;
import android.view.View;
public final class e32 extends aec {
    static {
        aec.h(new aec());
    }

    public static bec i(CharSequence charSequence, String str) {
        bec L = bec.L(e32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        f32 f32Var = (f32) view;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        f32Var.b.setText(charSequence);
        f32Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new f32(context, rtbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
