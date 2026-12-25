package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class pta extends xrc {
    static {
        xrc.h(new xrc());
    }

    public static yrc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        yrc M = yrc.M(pta.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        qta qtaVar = (qta) view;
        CharSequence charSequence = yrcVar.m;
        CharSequence charSequence2 = yrcVar.n;
        CharSequence charSequence3 = yrcVar.o;
        View.OnClickListener onClickListener = yrcVar.E;
        CharSequence charSequence4 = yrcVar.p;
        View.OnClickListener onClickListener2 = yrcVar.F;
        d81 d81Var = qtaVar.e;
        tj6 tj6Var = qtaVar.b;
        int i = 0;
        tj6Var.setText(s24.m(charSequence, tj6Var.getPaint().getFontMetricsInt(), false, null, 0));
        tj6 tj6Var2 = qtaVar.c;
        tj6Var2.setText(s24.m(charSequence2, tj6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        d81 d81Var2 = qtaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        d81Var2.setVisibility(i);
        d81Var2.setText(charSequence3);
        d81Var2.setOnClickListener(onClickListener);
        d81Var.setText(charSequence4);
        d81Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new qta(context, z6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
