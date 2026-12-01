package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class pga extends gdc {
    static {
        gdc.h(new gdc());
    }

    public static hdc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        hdc L = hdc.L(pga.class);
        L.m = str;
        L.n = charSequence;
        L.o = str2;
        L.E = onClickListener;
        L.p = charSequence2;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        qga qgaVar = (qga) view;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        CharSequence charSequence3 = hdcVar.o;
        View.OnClickListener onClickListener = hdcVar.E;
        CharSequence charSequence4 = hdcVar.p;
        View.OnClickListener onClickListener2 = hdcVar.F;
        o51 o51Var = qgaVar.e;
        t96 t96Var = qgaVar.b;
        int i = 0;
        t96Var.setText(yw3.m(charSequence, t96Var.getPaint().getFontMetricsInt(), false, null, 0));
        t96 t96Var2 = qgaVar.c;
        t96Var2.setText(yw3.m(charSequence2, t96Var2.getPaint().getFontMetricsInt(), false, null, 0));
        o51 o51Var2 = qgaVar.d;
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
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new qga(context, atbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
