package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
public final class sm9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        tm9 tm9Var = (tm9) view;
        psc pscVar = (psc) v6fVar.H;
        int i = v6fVar.A;
        String str = (String) v6fVar.m;
        boolean z2 = v6fVar.e;
        ule uleVar = tm9Var.S;
        lc9 lc9Var = tm9Var.c;
        rm9 rm9Var = tm9Var.g0;
        if (rm9Var == null || tm9Var.f0 != pscVar.document.id) {
            tm9Var.f0 = pscVar.document.id;
            if (rm9Var != null) {
                rm9Var.o(lc9Var);
            }
            ?? cnVar = new cn(3, tm9Var.e0, pscVar.document);
            tm9Var.g0 = cnVar;
            ane.x(tm9Var, cnVar, yle.y8, uleVar, PorterDuff.Mode.SRC_IN);
        }
        if (lc9Var.isAttachedToWindow()) {
            tm9Var.g0.b(lc9Var);
        }
        SpannableStringBuilder spannableStringBuilder = pscVar.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = nm.y1(spannableStringBuilder, str, uleVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new s6f(nm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        tm9Var.k(spannableStringBuilder, 0, tm9Var.g0);
        tm9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new tm9(i, uleVar, context);
    }
}
