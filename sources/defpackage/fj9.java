package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class fj9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        gj9 gj9Var = (gj9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) rfcVar.H;
        int i = rfcVar.A;
        String str = (String) rfcVar.m;
        boolean z2 = rfcVar.e;
        gj9Var.getClass();
        ShapeDrawable K = lvb.K(pl.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        SpannableStringBuilder spannableStringBuilder = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = pl.w1(spannableStringBuilder, str, gj9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new ofc(pl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        gj9Var.j(spannableStringBuilder, 0, K);
        gj9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        b8 b8Var = new b8(0, hvbVar, context, false, false);
        b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        b8Var.c(lvb.E8, lvb.F8);
        b8Var.g(-1, PorterDuff.Mode.MULTIPLY);
        b8Var.c.setTranslationX(pl.M(2.0f));
        b8Var.a(2);
        b8Var.setBackground(null);
        return b8Var;
    }
}
