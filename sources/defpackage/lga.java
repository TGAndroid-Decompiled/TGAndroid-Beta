package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class lga extends bdc {
    static {
        bdc.h(new bdc());
    }

    public static cdc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        cdc K = cdc.K(lga.class);
        K.m = str;
        K.n = charSequence;
        K.o = str2;
        K.E = onClickListener;
        K.p = charSequence2;
        K.F = onClickListener2;
        return K;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        mga mgaVar = (mga) view;
        CharSequence charSequence = cdcVar.m;
        CharSequence charSequence2 = cdcVar.n;
        CharSequence charSequence3 = cdcVar.o;
        View.OnClickListener onClickListener = cdcVar.E;
        CharSequence charSequence4 = cdcVar.p;
        View.OnClickListener onClickListener2 = cdcVar.F;
        o51 o51Var = mgaVar.e;
        t96 t96Var = mgaVar.b;
        int i = 0;
        t96Var.setText(yw3.m(charSequence, t96Var.getPaint().getFontMetricsInt(), false, null, 0));
        t96 t96Var2 = mgaVar.c;
        t96Var2.setText(yw3.m(charSequence2, t96Var2.getPaint().getFontMetricsInt(), false, null, 0));
        o51 o51Var2 = mgaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        o51Var2.setVisibility(i);
        o51Var2.setText(charSequence3);
        o51Var2.setOnClickListener(onClickListener);
        o51Var.setText(charSequence4);
        o51Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new mga(context, vsbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
