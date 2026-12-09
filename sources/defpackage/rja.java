package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class rja extends rgc {
    static {
        rgc.h(new rgc());
    }

    public static sgc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        sgc L = sgc.L(rja.class);
        L.m = str;
        L.n = charSequence;
        L.o = str2;
        L.E = onClickListener;
        L.p = charSequence2;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        sja sjaVar = (sja) view;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        CharSequence charSequence3 = sgcVar.o;
        View.OnClickListener onClickListener = sgcVar.E;
        CharSequence charSequence4 = sgcVar.p;
        View.OnClickListener onClickListener2 = sgcVar.F;
        l61 l61Var = sjaVar.e;
        ic6 ic6Var = sjaVar.b;
        int i = 0;
        ic6Var.setText(dy3.m(charSequence, ic6Var.getPaint().getFontMetricsInt(), false, null, 0));
        ic6 ic6Var2 = sjaVar.c;
        ic6Var2.setText(dy3.m(charSequence2, ic6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        l61 l61Var2 = sjaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        l61Var2.setVisibility(i);
        l61Var2.setText(charSequence3);
        l61Var2.setOnClickListener(onClickListener);
        l61Var.setText(charSequence4);
        l61Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new sja(context, iwbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
