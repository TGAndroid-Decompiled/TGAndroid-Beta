package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
public final class hm9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        im9 im9Var = (im9) view;
        jsc jscVar = (jsc) v6fVar.H;
        int i = v6fVar.A;
        String str = (String) v6fVar.m;
        boolean z2 = v6fVar.e;
        im9Var.getClass();
        ShapeDrawable I = yle.I(nm.M(20.0f), jscVar.center_color | (-16777216));
        SpannableStringBuilder spannableStringBuilder = jscVar.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = nm.y1(spannableStringBuilder, str, im9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new s6f(nm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        im9Var.k(spannableStringBuilder, 0, I);
        im9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        a8 a8Var = new a8(0, uleVar, context, false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.c(yle.y8, yle.z8);
        a8Var.h(-1, PorterDuff.Mode.MULTIPLY);
        a8Var.c.setTranslationX(nm.M(2.0f));
        a8Var.a(2);
        a8Var.setBackground(null);
        return a8Var;
    }
}
