package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class ala extends jic {
    static {
        jic.h(new jic());
    }

    public static kic i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        kic M = kic.M(ala.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        bla blaVar = (bla) view;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        CharSequence charSequence3 = kicVar.o;
        View.OnClickListener onClickListener = kicVar.E;
        CharSequence charSequence4 = kicVar.p;
        View.OnClickListener onClickListener2 = kicVar.F;
        o61 o61Var = blaVar.e;
        id6 id6Var = blaVar.b;
        int i = 0;
        id6Var.setText(ry3.m(charSequence, id6Var.getPaint().getFontMetricsInt(), false, null, 0));
        id6 id6Var2 = blaVar.c;
        id6Var2.setText(ry3.m(charSequence2, id6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        o61 o61Var2 = blaVar.d;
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
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new bla(context, cybVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
