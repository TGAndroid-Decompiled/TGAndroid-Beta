package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ii9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ji9 ji9Var = (ji9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) becVar.H;
        int i = becVar.A;
        String str = (String) becVar.m;
        boolean z2 = becVar.e;
        n79 n79Var = ji9Var.c;
        hi9 hi9Var = ji9Var.b0;
        if (hi9Var == null || ji9Var.a0 != stargiftattributemodel.document.id) {
            ji9Var.a0 = stargiftattributemodel.document.id;
            if (hi9Var != null) {
                hi9Var.o(n79Var);
            }
            ji9Var.b0 = new dm(3, ji9Var.W, stargiftattributemodel.document);
        }
        if (n79Var.isAttachedToWindow()) {
            ji9Var.b0.b(n79Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = ol.v1(spannableStringBuilder, str, ji9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new ydc(ol.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ji9Var.j(spannableStringBuilder, 0, ji9Var.b0);
        ji9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new ji9(i, rtbVar, context);
    }
}
