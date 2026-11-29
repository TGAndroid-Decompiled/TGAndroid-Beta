package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class if9 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        jf9 jf9Var = (jf9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ebcVar.H;
        int i = ebcVar.A;
        String str = (String) ebcVar.m;
        boolean z2 = ebcVar.e;
        jf9Var.getClass();
        ShapeDrawable K = brb.K(hm.L(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        SpannableStringBuilder spannableStringBuilder = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = hm.u1(spannableStringBuilder, str, jf9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new bbc(hm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        jf9Var.j(spannableStringBuilder, 0, K);
        jf9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        a8 a8Var = new a8(0, wqbVar, context, false, false);
        a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        a8Var.c(brb.E8, brb.F8);
        a8Var.g(-1, PorterDuff.Mode.MULTIPLY);
        a8Var.c.setTranslationX(hm.L(2.0f));
        a8Var.a(2);
        a8Var.setBackground(null);
        return a8Var;
    }
}
