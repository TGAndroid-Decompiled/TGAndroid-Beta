package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class hua extends kce {
    static {
        kce.h(new kce());
    }

    public static lce i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        lce M = lce.M(hua.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        iua iuaVar = (iua) view;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        CharSequence charSequence3 = lceVar.o;
        View.OnClickListener onClickListener = lceVar.E;
        CharSequence charSequence4 = lceVar.p;
        View.OnClickListener onClickListener2 = lceVar.F;
        z71 z71Var = iuaVar.e;
        pj6 pj6Var = iuaVar.b;
        int i = 0;
        pj6Var.setText(p24.m(charSequence, pj6Var.getPaint().getFontMetricsInt(), false, null, 0));
        pj6 pj6Var2 = iuaVar.c;
        pj6Var2.setText(p24.m(charSequence2, pj6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        z71 z71Var2 = iuaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        z71Var2.setVisibility(i);
        z71Var2.setText(charSequence3);
        z71Var2.setOnClickListener(onClickListener);
        z71Var.setText(charSequence4);
        z71Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new iua(context, krdVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
