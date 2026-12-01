package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class oga extends edc {
    static {
        edc.h(new edc());
    }

    public static fdc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        fdc L = fdc.L(oga.class);
        L.m = str;
        L.n = charSequence;
        L.o = str2;
        L.E = onClickListener;
        L.p = charSequence2;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        pga pgaVar = (pga) view;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        CharSequence charSequence3 = fdcVar.o;
        View.OnClickListener onClickListener = fdcVar.E;
        CharSequence charSequence4 = fdcVar.p;
        View.OnClickListener onClickListener2 = fdcVar.F;
        o51 o51Var = pgaVar.e;
        t96 t96Var = pgaVar.b;
        int i = 0;
        t96Var.setText(zw3.m(charSequence, t96Var.getPaint().getFontMetricsInt(), false, null, 0));
        t96 t96Var2 = pgaVar.c;
        t96Var2.setText(zw3.m(charSequence2, t96Var2.getPaint().getFontMetricsInt(), false, null, 0));
        o51 o51Var2 = pgaVar.d;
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
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new pga(context, ysbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
