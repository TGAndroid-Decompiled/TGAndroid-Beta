package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class qj9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        rj9 rj9Var = (rj9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) yfcVar.H;
        int i = yfcVar.A;
        String str = (String) yfcVar.m;
        boolean z2 = yfcVar.e;
        rj9Var.getClass();
        ShapeDrawable K = svb.K(ul.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        SpannableStringBuilder spannableStringBuilder = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = ul.w1(spannableStringBuilder, str, rj9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new vfc(ul.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        rj9Var.k(spannableStringBuilder, 0, K);
        rj9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        c8 c8Var = new c8(0, nvbVar, context, false, false);
        c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        c8Var.c(svb.E8, svb.F8);
        c8Var.h(-1, PorterDuff.Mode.MULTIPLY);
        c8Var.c.setTranslationX(ul.M(2.0f));
        c8Var.a(2);
        c8Var.setBackground(null);
        return c8Var;
    }
}
