package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eea extends sac {
    static {
        sac.h(new sac());
    }

    public static tac i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        tac K = tac.K(eea.class);
        K.m = str;
        K.n = charSequence;
        K.o = str2;
        K.E = onClickListener;
        K.p = charSequence2;
        K.F = onClickListener2;
        return K;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        fea feaVar = (fea) view;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        CharSequence charSequence3 = tacVar.o;
        View.OnClickListener onClickListener = tacVar.E;
        CharSequence charSequence4 = tacVar.p;
        View.OnClickListener onClickListener2 = tacVar.F;
        d51 d51Var = feaVar.e;
        s76 s76Var = feaVar.b;
        int i = 0;
        s76Var.setText(yv3.m(charSequence, s76Var.getPaint().getFontMetricsInt(), false, null, 0));
        s76 s76Var2 = feaVar.c;
        s76Var2.setText(yv3.m(charSequence2, s76Var2.getPaint().getFontMetricsInt(), false, null, 0));
        d51 d51Var2 = feaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        d51Var2.setVisibility(i);
        d51Var2.setText(charSequence3);
        d51Var2.setOnClickListener(onClickListener);
        d51Var.setText(charSequence4);
        d51Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new fea(context, kqbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
