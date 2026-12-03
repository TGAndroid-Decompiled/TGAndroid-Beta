package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class dha extends aec {
    static {
        aec.h(new aec());
    }

    public static bec i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        bec L = bec.L(dha.class);
        L.m = str;
        L.n = charSequence;
        L.o = str2;
        L.E = onClickListener;
        L.p = charSequence2;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        eha ehaVar = (eha) view;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        CharSequence charSequence3 = becVar.o;
        View.OnClickListener onClickListener = becVar.E;
        CharSequence charSequence4 = becVar.p;
        View.OnClickListener onClickListener2 = becVar.F;
        a61 a61Var = ehaVar.e;
        ma6 ma6Var = ehaVar.b;
        int i = 0;
        ma6Var.setText(sx3.m(charSequence, ma6Var.getPaint().getFontMetricsInt(), false, null, 0));
        ma6 ma6Var2 = ehaVar.c;
        ma6Var2.setText(sx3.m(charSequence2, ma6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        a61 a61Var2 = ehaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        a61Var2.setVisibility(i);
        a61Var2.setText(charSequence3);
        a61Var2.setOnClickListener(onClickListener);
        a61Var.setText(charSequence4);
        a61Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new eha(context, rtbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
