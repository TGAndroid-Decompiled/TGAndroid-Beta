package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class lia extends qfc {
    static {
        qfc.h(new qfc());
    }

    public static rfc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        rfc L = rfc.L(lia.class);
        L.m = str;
        L.n = charSequence;
        L.o = str2;
        L.E = onClickListener;
        L.p = charSequence2;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        mia miaVar = (mia) view;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        CharSequence charSequence3 = rfcVar.o;
        View.OnClickListener onClickListener = rfcVar.E;
        CharSequence charSequence4 = rfcVar.p;
        View.OnClickListener onClickListener2 = rfcVar.F;
        b61 b61Var = miaVar.e;
        ya6 ya6Var = miaVar.b;
        int i = 0;
        ya6Var.setText(ux3.m(charSequence, ya6Var.getPaint().getFontMetricsInt(), false, null, 0));
        ya6 ya6Var2 = miaVar.c;
        ya6Var2.setText(ux3.m(charSequence2, ya6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        b61 b61Var2 = miaVar.d;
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
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new mia(context, hvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
