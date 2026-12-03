package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class li9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        mi9 mi9Var = (mi9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) becVar.H;
        int i = becVar.A;
        String str = (String) becVar.m;
        boolean z2 = becVar.e;
        rtb rtbVar = mi9Var.P;
        n79 n79Var = mi9Var.c;
        ki9 ki9Var = mi9Var.b0;
        if (ki9Var == null || mi9Var.a0 != stargiftattributepattern.document.id) {
            mi9Var.a0 = stargiftattributepattern.document.id;
            if (ki9Var != null) {
                ki9Var.o(n79Var);
            }
            ?? dmVar = new dm(3, mi9Var.W, stargiftattributepattern.document);
            mi9Var.b0 = dmVar;
            uub.x(mi9Var, dmVar, wtb.E8, rtbVar, PorterDuff.Mode.SRC_IN);
        }
        if (n79Var.isAttachedToWindow()) {
            mi9Var.b0.b(n79Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = ol.v1(spannableStringBuilder, str, rtbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new ydc(ol.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        mi9Var.j(spannableStringBuilder, 0, mi9Var.b0);
        mi9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new mi9(i, rtbVar, context);
    }
}
