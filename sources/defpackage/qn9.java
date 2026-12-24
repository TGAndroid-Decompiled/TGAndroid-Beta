package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class qn9 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        rn9 rn9Var = (rn9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ykcVar.H;
        int i = ykcVar.A;
        String str = (String) ykcVar.m;
        boolean z2 = ykcVar.e;
        fd9 fd9Var = rn9Var.c;
        pn9 pn9Var = rn9Var.d0;
        if (pn9Var == null || rn9Var.c0 != stargiftattributemodel.document.id) {
            rn9Var.c0 = stargiftattributemodel.document.id;
            if (pn9Var != null) {
                pn9Var.o(fd9Var);
            }
            rn9Var.d0 = new qm(3, rn9Var.b0, stargiftattributemodel.document);
        }
        if (fd9Var.isAttachedToWindow()) {
            rn9Var.d0.b(fd9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.y1(spannableStringBuilder, str, rn9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new vkc(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        rn9Var.k(spannableStringBuilder, 0, rn9Var.d0);
        rn9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new rn9(i, k0cVar, context);
    }
}
