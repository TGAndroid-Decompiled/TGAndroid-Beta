package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class fu9 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        gu9 gu9Var = (gu9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) lceVar.H;
        int i = lceVar.A;
        String str = (String) lceVar.m;
        boolean z2 = lceVar.e;
        krd krdVar = gu9Var.S;
        tj9 tj9Var = gu9Var.c;
        eu9 eu9Var = gu9Var.g0;
        if (eu9Var == null || gu9Var.f0 != stargiftattributepattern.document.id) {
            gu9Var.f0 = stargiftattributepattern.document.id;
            if (eu9Var != null) {
                eu9Var.o(tj9Var);
            }
            ?? pnVar = new pn(3, gu9Var.e0, stargiftattributepattern.document);
            gu9Var.g0 = pnVar;
            qsd.x(gu9Var, pnVar, ord.y8, krdVar, PorterDuff.Mode.SRC_IN);
        }
        if (tj9Var.isAttachedToWindow()) {
            gu9Var.g0.b(tj9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = an.y1(spannableStringBuilder, str, krdVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new ice(an.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        gu9Var.k(spannableStringBuilder, 0, gu9Var.g0);
        gu9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new gu9(i, krdVar, context);
    }
}
