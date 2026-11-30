package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class kfa extends zbc {
    static {
        zbc.h(new zbc());
    }

    public static acc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        acc K = acc.K(kfa.class);
        K.m = str;
        K.n = charSequence;
        K.o = str2;
        K.E = onClickListener;
        K.p = charSequence2;
        K.F = onClickListener2;
        return K;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        lfa lfaVar = (lfa) view;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        CharSequence charSequence3 = accVar.o;
        View.OnClickListener onClickListener = accVar.E;
        CharSequence charSequence4 = accVar.p;
        View.OnClickListener onClickListener2 = accVar.F;
        d51 d51Var = lfaVar.e;
        v86 v86Var = lfaVar.b;
        int i = 0;
        v86Var.setText(bw3.m(charSequence, v86Var.getPaint().getFontMetricsInt(), false, null, 0));
        v86 v86Var2 = lfaVar.c;
        v86Var2.setText(bw3.m(charSequence2, v86Var2.getPaint().getFontMetricsInt(), false, null, 0));
        d51 d51Var2 = lfaVar.d;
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
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new lfa(context, trbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
