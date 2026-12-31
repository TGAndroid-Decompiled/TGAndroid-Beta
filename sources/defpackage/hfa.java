package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class hfa extends zef {
    static {
        zef.h(new zef());
    }

    public static aff i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        aff M = aff.M(hfa.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ifa ifaVar = (ifa) view;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        CharSequence charSequence3 = affVar.o;
        View.OnClickListener onClickListener = affVar.E;
        CharSequence charSequence4 = affVar.p;
        View.OnClickListener onClickListener2 = affVar.F;
        k61 k61Var = ifaVar.e;
        aa6 aa6Var = ifaVar.b;
        int i = 0;
        aa6Var.setText(wx3.m(charSequence, aa6Var.getPaint().getFontMetricsInt(), false, null, 0));
        aa6 aa6Var2 = ifaVar.c;
        aa6Var2.setText(wx3.m(charSequence2, aa6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        k61 k61Var2 = ifaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        k61Var2.setVisibility(i);
        k61Var2.setText(charSequence3);
        k61Var2.setOnClickListener(onClickListener);
        k61Var.setText(charSequence4);
        k61Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new ifa(context, wueVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
