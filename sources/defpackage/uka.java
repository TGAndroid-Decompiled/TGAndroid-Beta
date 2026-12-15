package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class uka extends yhc {
    static {
        yhc.h(new yhc());
    }

    public static zhc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        zhc M = zhc.M(uka.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        vka vkaVar = (vka) view;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        CharSequence charSequence3 = zhcVar.o;
        View.OnClickListener onClickListener = zhcVar.E;
        CharSequence charSequence4 = zhcVar.p;
        View.OnClickListener onClickListener2 = zhcVar.F;
        o61 o61Var = vkaVar.e;
        dd6 dd6Var = vkaVar.b;
        int i = 0;
        dd6Var.setText(oy3.m(charSequence, dd6Var.getPaint().getFontMetricsInt(), false, null, 0));
        dd6 dd6Var2 = vkaVar.c;
        dd6Var2.setText(oy3.m(charSequence2, dd6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        o61 o61Var2 = vkaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        o61Var2.setVisibility(i);
        o61Var2.setText(charSequence3);
        o61Var2.setOnClickListener(onClickListener);
        o61Var.setText(charSequence4);
        o61Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new vka(context, rxbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
