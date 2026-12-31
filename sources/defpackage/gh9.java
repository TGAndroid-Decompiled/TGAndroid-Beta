package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
public final class gh9 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        hh9 hh9Var = (hh9) view;
        zwc zwcVar = (zwc) affVar.H;
        int i = affVar.A;
        String str = (String) affVar.m;
        boolean z2 = affVar.e;
        wue wueVar = hh9Var.S;
        d79 d79Var = hh9Var.c;
        fh9 fh9Var = hh9Var.g0;
        if (fh9Var == null || hh9Var.f0 != zwcVar.document.id) {
            hh9Var.f0 = zwcVar.document.id;
            if (fh9Var != null) {
                fh9Var.o(d79Var);
            }
            ?? enVar = new en(3, hh9Var.e0, zwcVar.document);
            hh9Var.g0 = enVar;
            bwe.x(hh9Var, enVar, ave.y8, wueVar, PorterDuff.Mode.SRC_IN);
        }
        if (d79Var.isAttachedToWindow()) {
            hh9Var.g0.b(d79Var);
        }
        SpannableStringBuilder spannableStringBuilder = zwcVar.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = pm.y1(spannableStringBuilder, str, wueVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new xef(pm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        hh9Var.k(spannableStringBuilder, 0, hh9Var.g0);
        hh9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new hh9(i, wueVar, context);
    }
}
