package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class sj9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        tj9 tj9Var = (tj9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) rfcVar.H;
        int i = rfcVar.A;
        String str = (String) rfcVar.m;
        boolean z2 = rfcVar.e;
        hvb hvbVar = tj9Var.P;
        x89 x89Var = tj9Var.c;
        rj9 rj9Var = tj9Var.b0;
        if (rj9Var == null || tj9Var.a0 != stargiftattributepattern.document.id) {
            tj9Var.a0 = stargiftattributepattern.document.id;
            if (rj9Var != null) {
                rj9Var.o(x89Var);
            }
            ?? emVar = new em(3, tj9Var.W, stargiftattributepattern.document);
            tj9Var.b0 = emVar;
            jwb.x(tj9Var, emVar, lvb.E8, hvbVar, PorterDuff.Mode.SRC_IN);
        }
        if (x89Var.isAttachedToWindow()) {
            tj9Var.b0.b(x89Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = pl.w1(spannableStringBuilder, str, hvbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new ofc(pl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        tj9Var.j(spannableStringBuilder, 0, tj9Var.b0);
        tj9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new tj9(i, hvbVar, context);
    }
}
