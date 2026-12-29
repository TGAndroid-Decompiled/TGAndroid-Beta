package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
public final class pm9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        qm9 qm9Var = (qm9) view;
        lsc lscVar = (lsc) v6fVar.H;
        int i = v6fVar.A;
        String str = (String) v6fVar.m;
        boolean z2 = v6fVar.e;
        lc9 lc9Var = qm9Var.c;
        om9 om9Var = qm9Var.g0;
        if (om9Var == null || qm9Var.f0 != lscVar.document.id) {
            qm9Var.f0 = lscVar.document.id;
            if (om9Var != null) {
                om9Var.o(lc9Var);
            }
            qm9Var.g0 = new cn(3, qm9Var.e0, lscVar.document);
        }
        if (lc9Var.isAttachedToWindow()) {
            qm9Var.g0.b(lc9Var);
        }
        SpannableStringBuilder spannableStringBuilder = lscVar.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = nm.y1(spannableStringBuilder, str, qm9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new s6f(nm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        qm9Var.k(spannableStringBuilder, 0, qm9Var.g0);
        qm9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new qm9(i, uleVar, context);
    }
}
