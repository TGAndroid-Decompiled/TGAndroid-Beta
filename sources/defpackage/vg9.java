package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
public final class vg9 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        wg9 wg9Var = (wg9) view;
        twc twcVar = (twc) affVar.H;
        int i = affVar.A;
        String str = (String) affVar.m;
        boolean z2 = affVar.e;
        wg9Var.getClass();
        ShapeDrawable I = ave.I(pm.M(20.0f), twcVar.center_color | (-16777216));
        SpannableStringBuilder spannableStringBuilder = twcVar.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = pm.y1(spannableStringBuilder, str, wg9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new xef(pm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        wg9Var.k(spannableStringBuilder, 0, I);
        wg9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        c8 c8Var = new c8(0, wueVar, context, false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c8Var.c(ave.y8, ave.z8);
        c8Var.h(-1, PorterDuff.Mode.MULTIPLY);
        c8Var.c.setTranslationX(pm.M(2.0f));
        c8Var.a(2);
        c8Var.setBackground(null);
        return c8Var;
    }
}
