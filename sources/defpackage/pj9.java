package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class pj9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        qj9 qj9Var = (qj9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) rfcVar.H;
        int i = rfcVar.A;
        String str = (String) rfcVar.m;
        boolean z2 = rfcVar.e;
        x89 x89Var = qj9Var.c;
        oj9 oj9Var = qj9Var.b0;
        if (oj9Var == null || qj9Var.a0 != stargiftattributemodel.document.id) {
            qj9Var.a0 = stargiftattributemodel.document.id;
            if (oj9Var != null) {
                oj9Var.o(x89Var);
            }
            qj9Var.b0 = new em(3, qj9Var.W, stargiftattributemodel.document);
        }
        if (x89Var.isAttachedToWindow()) {
            qj9Var.b0.b(x89Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = pl.w1(spannableStringBuilder, str, qj9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new ofc(pl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        qj9Var.j(spannableStringBuilder, 0, qj9Var.b0);
        qj9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new qj9(i, hvbVar, context);
    }
}
