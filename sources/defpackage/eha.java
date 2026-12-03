package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eha extends bec {
    static {
        bec.h(new bec());
    }

    public static cec i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        cec L = cec.L(eha.class);
        L.m = str;
        L.n = charSequence;
        L.o = str2;
        L.E = onClickListener;
        L.p = charSequence2;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        fha fhaVar = (fha) view;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        CharSequence charSequence3 = cecVar.o;
        View.OnClickListener onClickListener = cecVar.E;
        CharSequence charSequence4 = cecVar.p;
        View.OnClickListener onClickListener2 = cecVar.F;
        b61 b61Var = fhaVar.e;
        oa6 oa6Var = fhaVar.b;
        int i = 0;
        oa6Var.setText(tx3.m(charSequence, oa6Var.getPaint().getFontMetricsInt(), false, null, 0));
        oa6 oa6Var2 = fhaVar.c;
        oa6Var2.setText(tx3.m(charSequence2, oa6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        b61 b61Var2 = fhaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        b61Var2.setVisibility(i);
        b61Var2.setText(charSequence3);
        b61Var2.setOnClickListener(onClickListener);
        b61Var.setText(charSequence4);
        b61Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new fha(context, stbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
