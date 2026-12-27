package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class cu9 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        du9 du9Var = (du9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) lceVar.H;
        int i = lceVar.A;
        String str = (String) lceVar.m;
        boolean z2 = lceVar.e;
        tj9 tj9Var = du9Var.c;
        bu9 bu9Var = du9Var.g0;
        if (bu9Var == null || du9Var.f0 != stargiftattributemodel.document.id) {
            du9Var.f0 = stargiftattributemodel.document.id;
            if (bu9Var != null) {
                bu9Var.o(tj9Var);
            }
            du9Var.g0 = new pn(3, du9Var.e0, stargiftattributemodel.document);
        }
        if (tj9Var.isAttachedToWindow()) {
            du9Var.g0.b(tj9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = an.y1(spannableStringBuilder, str, du9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new ice(an.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        du9Var.k(spannableStringBuilder, 0, du9Var.g0);
        du9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new du9(i, krdVar, context);
    }
}
