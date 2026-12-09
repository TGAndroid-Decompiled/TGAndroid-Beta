package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class nk9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ok9 ok9Var = (ok9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) sgcVar.H;
        int i = sgcVar.A;
        String str = (String) sgcVar.m;
        boolean z2 = sgcVar.e;
        ok9Var.getClass();
        ShapeDrawable K = nwb.K(bm.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        SpannableStringBuilder spannableStringBuilder = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.x1(spannableStringBuilder, str, ok9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new pgc(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ok9Var.k(spannableStringBuilder, 0, K);
        ok9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        c8 c8Var = new c8(0, iwbVar, context, false, false);
        c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        c8Var.c(nwb.E8, nwb.F8);
        c8Var.h(-1, PorterDuff.Mode.MULTIPLY);
        c8Var.c.setTranslationX(bm.M(2.0f));
        c8Var.a(2);
        c8Var.setBackground(null);
        return c8Var;
    }
}
