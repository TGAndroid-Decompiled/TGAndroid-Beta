package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class pua extends gtc {
    static {
        gtc.h(new gtc());
    }

    public static htc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        htc M = htc.M(pua.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        qua quaVar = (qua) view;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        CharSequence charSequence3 = htcVar.o;
        View.OnClickListener onClickListener = htcVar.E;
        CharSequence charSequence4 = htcVar.p;
        View.OnClickListener onClickListener2 = htcVar.F;
        f81 f81Var = quaVar.e;
        vj6 vj6Var = quaVar.b;
        int i = 0;
        vj6Var.setText(u24.m(charSequence, vj6Var.getPaint().getFontMetricsInt(), false, null, 0));
        vj6 vj6Var2 = quaVar.c;
        vj6Var2.setText(u24.m(charSequence2, vj6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        f81 f81Var2 = quaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        f81Var2.setVisibility(i);
        f81Var2.setText(charSequence3);
        f81Var2.setOnClickListener(onClickListener);
        f81Var.setText(charSequence4);
        f81Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new qua(context, h8cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
