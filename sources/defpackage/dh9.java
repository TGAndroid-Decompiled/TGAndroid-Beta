package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
public final class dh9 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        eh9 eh9Var = (eh9) view;
        vwc vwcVar = (vwc) affVar.H;
        int i = affVar.A;
        String str = (String) affVar.m;
        boolean z2 = affVar.e;
        d79 d79Var = eh9Var.c;
        ch9 ch9Var = eh9Var.g0;
        if (ch9Var == null || eh9Var.f0 != vwcVar.document.id) {
            eh9Var.f0 = vwcVar.document.id;
            if (ch9Var != null) {
                ch9Var.o(d79Var);
            }
            eh9Var.g0 = new en(3, eh9Var.e0, vwcVar.document);
        }
        if (d79Var.isAttachedToWindow()) {
            eh9Var.g0.b(d79Var);
        }
        SpannableStringBuilder spannableStringBuilder = vwcVar.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = pm.y1(spannableStringBuilder, str, eh9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new xef(pm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        eh9Var.k(spannableStringBuilder, 0, eh9Var.g0);
        eh9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new eh9(i, wueVar, context);
    }
}
