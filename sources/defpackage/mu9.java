package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class mu9 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        nu9 nu9Var = (nu9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) htcVar.H;
        int i = htcVar.A;
        String str = (String) htcVar.m;
        boolean z2 = htcVar.e;
        h8c h8cVar = nu9Var.S;
        yj9 yj9Var = nu9Var.c;
        lu9 lu9Var = nu9Var.g0;
        if (lu9Var == null || nu9Var.f0 != stargiftattributepattern.document.id) {
            nu9Var.f0 = stargiftattributepattern.document.id;
            if (lu9Var != null) {
                lu9Var.o(yj9Var);
            }
            ?? rnVar = new rn(3, nu9Var.e0, stargiftattributepattern.document);
            nu9Var.g0 = rnVar;
            n9c.x(nu9Var, rnVar, l8c.y8, h8cVar, PorterDuff.Mode.SRC_IN);
        }
        if (yj9Var.isAttachedToWindow()) {
            nu9Var.g0.b(yj9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = cn.y1(spannableStringBuilder, str, h8cVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new etc(cn.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        nu9Var.k(spannableStringBuilder, 0, nu9Var.g0);
        nu9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new nu9(i, h8cVar, context);
    }
}
