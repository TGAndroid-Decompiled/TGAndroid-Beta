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
        a61 a61Var = fhaVar.e;
        na6 na6Var = fhaVar.b;
        int i = 0;
        na6Var.setText(sx3.m(charSequence, na6Var.getPaint().getFontMetricsInt(), false, null, 0));
        na6 na6Var2 = fhaVar.c;
        na6Var2.setText(sx3.m(charSequence2, na6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        a61 a61Var2 = fhaVar.d;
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
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new fha(context, stbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
