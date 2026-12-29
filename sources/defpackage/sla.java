package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class sla extends u6f {
    static {
        u6f.h(new u6f());
    }

    public static v6f i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        v6f M = v6f.M(sla.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        tla tlaVar = (tla) view;
        CharSequence charSequence = v6fVar.m;
        CharSequence charSequence2 = v6fVar.n;
        CharSequence charSequence3 = v6fVar.o;
        View.OnClickListener onClickListener = v6fVar.E;
        CharSequence charSequence4 = v6fVar.p;
        View.OnClickListener onClickListener2 = v6fVar.F;
        w61 w61Var = tlaVar.e;
        od6 od6Var = tlaVar.b;
        int i = 0;
        od6Var.setText(oz3.m(charSequence, od6Var.getPaint().getFontMetricsInt(), false, null, 0));
        od6 od6Var2 = tlaVar.c;
        od6Var2.setText(oz3.m(charSequence2, od6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        w61 w61Var2 = tlaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        w61Var2.setVisibility(i);
        w61Var2.setText(charSequence3);
        w61Var2.setOnClickListener(onClickListener);
        w61Var.setText(charSequence4);
        w61Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new tla(context, uleVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
